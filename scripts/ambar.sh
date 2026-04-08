#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
ENV_FILE="${ROOT_DIR}/.env"
ENV_EXAMPLE="${ROOT_DIR}/.env.example"

usage() {
  cat <<'EOF'
Uso:
  ./scripts/ambar.sh install         # prepara .env, builda e sobe app+db
  ./scripts/ambar.sh deploy          # atualiza main, sobe stack e roda smoke
  ./scripts/ambar.sh up              # sobe app+db (docker compose up -d --build)
  ./scripts/ambar.sh down            # para containers
  ./scripts/ambar.sh reset           # para e remove volume do banco
  ./scripts/ambar.sh logs [service]  # logs (app/db)
  ./scripts/ambar.sh status          # status dos containers
  ./scripts/ambar.sh smoke           # valida /api e /actuator/health
  ./scripts/ambar.sh local           # roda local com perfil dev-mock-jwt
EOF
}

require_cmd() {
  if ! command -v "$1" >/dev/null 2>&1; then
    echo "Comando obrigatório não encontrado: $1"
    exit 1
  fi
}

ensure_docker() {
  require_cmd docker
  if ! docker compose version >/dev/null 2>&1; then
    echo "docker compose plugin não encontrado."
    exit 1
  fi
}

ensure_env() {
  if [[ ! -f "${ENV_FILE}" ]]; then
    cp "${ENV_EXAMPLE}" "${ENV_FILE}"
    echo "Arquivo .env criado a partir de .env.example"
    echo "Revise POSTGRES_PASSWORD no arquivo .env"
  fi
}

docker_compose() {
  (cd "${ROOT_DIR}" && docker compose "$@")
}

update_main_branch() {
  require_cmd git
  if ! (cd "${ROOT_DIR}" && git rev-parse --is-inside-work-tree >/dev/null 2>&1); then
    echo "Diretório não é um repositório git: ${ROOT_DIR}"
    exit 1
  fi

  (cd "${ROOT_DIR}" && git fetch origin && git checkout main && git pull --ff-only origin main)
}

run_smoke() {
  require_cmd curl
  curl -fsS "http://localhost:8080/api" && echo
  curl -fsS "http://localhost:8080/actuator/health" && echo
  curl -fsS -H "Authorization: Bearer dev-ana" "http://localhost:8080/api/patients?page=0&size=5" && echo
}

wait_for_health() {
  local max_attempts=40
  local attempt=1

  echo "Aguardando app ficar saudável..."
  until curl -fsS "http://localhost:8080/actuator/health" | grep -q '"status":"UP"'; do
    if (( attempt >= max_attempts )); then
      echo "Timeout esperando health endpoint."
      docker_compose logs --tail=100 app
      exit 1
    fi
    attempt=$((attempt + 1))
    sleep 3
  done

  echo "Aplicação pronta: http://localhost:8080/api"
}

cmd="${1:-}"
case "${cmd}" in
  install)
    ensure_docker
    require_cmd curl
    ensure_env
    docker_compose up -d --build
    wait_for_health
    ;;
  deploy)
    ensure_docker
    ensure_env
    update_main_branch
    docker_compose up -d --build
    wait_for_health
    docker_compose ps
    run_smoke
    docker_compose logs --tail=80 app
    ;;
  up)
    ensure_docker
    ensure_env
    docker_compose up -d --build
    ;;
  down)
    ensure_docker
    docker_compose down
    ;;
  reset)
    ensure_docker
    docker_compose down -v
    ;;
  logs)
    ensure_docker
    service="${2:-}"
    if [[ -n "${service}" ]]; then
      docker_compose logs -f "${service}"
    else
      docker_compose logs -f
    fi
    ;;
  status)
    ensure_docker
    docker_compose ps
    ;;
  smoke)
    run_smoke
    ;;
  local)
    (cd "${ROOT_DIR}" && SPRING_PROFILES_ACTIVE=dev-mock-jwt ./gradlew bootRun)
    ;;
  *)
    usage
    exit 1
    ;;
esac
