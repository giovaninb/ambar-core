# Deploy no Ubuntu Server (Docker Compose)

Este guia cobre atualização de versão e diagnóstico rápido quando o container `app` fica em `Restarting`.

## Pré-requisitos no servidor

- Ubuntu com Docker instalado
- Docker Compose plugin (`docker compose`)
- Repositório clonado em uma pasta fixa (ex.: `/opt/ambar-core`)

## Primeiro deploy

```bash
cd /opt/ambar-core
cp .env.example .env
# edite POSTGRES_PASSWORD e demais variáveis
./scripts/ambar.sh install
```

## Atualizar para nova versão (deploy diário)

### Opção curta (recomendada)

```bash
cd ~/apps/ambar-core
./scripts/ambar.sh deploy
```

Esse comando já executa:
- `git fetch origin`
- `git checkout main`
- `git pull --ff-only origin main`
- `docker compose up -d --build`
- espera health `UP`
- `status` + `smoke` + últimos logs do app

### Opção manual (passo a passo)

```bash
cd /opt/ambar-core
git fetch origin
git checkout main
git pull --ff-only origin main
./scripts/ambar.sh up
./scripts/ambar.sh status
./scripts/ambar.sh smoke
```

## Comandos de operação

```bash
./scripts/ambar.sh status
./scripts/ambar.sh logs app
./scripts/ambar.sh logs db
./scripts/ambar.sh down
./scripts/ambar.sh reset
```

`reset` remove o volume do banco. Use com cuidado.

## Troubleshooting: `app` em Restarting

Se aparecer algo como:

```text
ambar-core-app ... Restarting (1) ...
```

execute:

```bash
./scripts/ambar.sh logs app
./scripts/ambar.sh logs db
```

### Causa comum 1: credenciais divergentes no Postgres

Se você alterou `POSTGRES_PASSWORD` no `.env` depois que o volume do banco já existia, o app pode falhar ao conectar.

Opções:

1. Voltar para a senha antiga no `.env`, ou
2. Recriar o banco (apaga dados locais de lab):

```bash
./scripts/ambar.sh reset
./scripts/ambar.sh install
```

### Causa comum 2: profile sem JWT mock em lab

Para ambiente sem IdP externo, use no `.env`:

```env
SPRING_PROFILES_ACTIVE=postgres,dev-mock-jwt
```

Depois:

```bash
./scripts/ambar.sh up
```

### Causa comum 3: porta ocupada

Se `8080` ou `5432` estiver ocupada:

```bash
docker ps
sudo lsof -i :8080
sudo lsof -i :5432
```

### Causa comum 4: `Unsupported Database: PostgreSQL 16.x`

Se o log do app mostrar erro do Flyway com `Unsupported Database: PostgreSQL 16.x`, a imagem da aplicação foi gerada sem o módulo de banco do Flyway para Postgres.

Atualize o código no servidor e faça rebuild:

```bash
git fetch origin
git checkout main
git pull --ff-only origin main
./scripts/ambar.sh up
./scripts/ambar.sh logs app
```

## Health e validação

- App info: `http://SERVER_IP:8080/api`
- Health: `http://SERVER_IP:8080/actuator/health`
- OpenAPI: `http://SERVER_IP:8080/v3/api-docs`
- Swagger UI: `http://SERVER_IP:8080/swagger-ui/index.html`
