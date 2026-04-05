#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
ENV_FILE="${ROOT_DIR}/.env"
ENV_EXAMPLE="${ROOT_DIR}/.env.example"

usage() {
  cat <<'EOF'
Uso:
  ./scripts/ambar.sh install         # prepara .env, builda e sobe app+db
  ./scripts/ambar.sh up              # sobe app+db (docker compose up -d --build)
  ./scripts/ambar.sh down            # para containers
  ./scripts/ambar.sh reset           # para e remove volume do banco
  ./scripts/ambar.sh logs [service]  # logs (app/db)
  ./scripts/ambar.sh status          # status dos containers
  ./scripts/ambar.sh smoke           # valida /api e /actuator/health
  ./scripts/ambar.sh local           # roda local com perfil dev-mock-jwt
EOF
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

wait_for_health() {
  local max_attempts=40
  local attempt=1

  echo "Aguardando app ficar saudável..."
  until curl -fsS "http://localhost:8080/actuator/health" | rg -q '"status":"UP"'; do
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
    ensure_env
    docker_compose up -d --build
    wait_for_health
    ;;
  up)
    ensure_env
    docker_compose up -d --build
    ;;
  down)
    docker_compose down
    ;;
  reset)
    docker_compose down -v
    ;;
  logs)
    service="${2:-}"
    if [[ -n "${service}" ]]; then
      docker_compose logs -f "${service}"
    else
      docker_compose logs -f
    fi
    ;;
  status)
    docker_compose ps
    ;;
  smoke)
    curl -fsS "http://localhost:8080/api" && echo
    curl -fsS "http://localhost:8080/actuator/health" && echo
    ;;
  local)
    (cd "${ROOT_DIR}" && SPRING_PROFILES_ACTIVE=dev-mock-jwt ./gradlew bootRun)
    ;;
  *)
    usage
    exit 1
    ;;
esac
