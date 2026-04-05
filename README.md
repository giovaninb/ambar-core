# Ambar Core

Backend Spring Boot do ecossistema Ambar (monólito modular).

## Pré-requisitos

- **IntelliJ IDEA** (Community ou Ultimate), com suporte a Gradle e Java.
- **JDK 21** (o Gradle pode baixar via toolchain Foojay se não houver JDK 21 instalado).
- Opcional: **Docker** ou **PostgreSQL** local, se for usar o perfil `postgres`.

## Abrir o projeto no IntelliJ

1. **File → Open…** e selecione a pasta `ambar-core` (a que contém `build.gradle.kts` e `settings.gradle.kts`).
2. Quando o IntelliJ perguntar, importe como **Gradle**.
3. Aguarde o **sync do Gradle** terminar (ícone de elefante na barra de status).

### Configurar o JDK do projeto

1. **File → Project Structure → Project**
   - **SDK:** 21 (se não aparecer, **Add SDK → Download JDK…** e escolha versão 21).
2. **File → Settings → Build, Execution, Deployment → Build Tools → Gradle**
   - **Gradle JVM:** mesmo JDK 21 (recomendado).

## Executar a aplicação

### Opção A — IntelliJ (Application, funciona em Community e Ultimate)

Se o tipo **Spring Boot** não aparecer no IntelliJ, use **Application**:

1. **Run → Edit Configurations…**
2. Clique em **+** e selecione **Application**.
3. Preencha os campos:
   - **Name:** `AmbarCore (dev-mock-jwt)`
   - **Build and run (campo da esquerda / JRE):** selecione **Java 21**
   - **Build and run (campo da direita / classpath):** selecione **`ambar-core.main`**
   - **Main class:** `com.ambar.core.AmbarCoreApplication`
   - **Working directory:** pasta `ambar-core`
   - **Environment variables:** `SPRING_PROFILES_ACTIVE=dev-mock-jwt`
4. Clique em **Apply** e depois **Run**.

Por padrão sobe em **http://localhost:8080** com **H2 em memória** (dados não persistem após parar o processo).

> Comportamento esperado no navegador:
> - `http://localhost:8080` redireciona para `http://localhost:8080/api`
> - `http://localhost:8080/api` retorna JSON de health básico do serviço

### Print da configuração no IntelliJ (Application)

![Run Configuration - Application](file:///Users/giggio/.cursor/projects/Users-giggio-Projects-ambar/assets/image-56017f7d-fa6c-45bb-bd89-28eb7ced7968.png)

### Opção B — Gradle

No terminal integrado ou na aba **Gradle**:

```bash
SPRING_PROFILES_ACTIVE=dev-mock-jwt ./gradlew bootRun
```

## Verificar se está no ar

- `GET http://localhost:8080/api` — JSON com `service` e `status`
- `GET http://localhost:8080/actuator/health` — `{"status":"UP"}`
- `GET http://localhost:8080/actuator/health/liveness` — liveness probe
- `GET http://localhost:8080/actuator/health/readiness` — readiness probe
- `GET http://localhost:8080/api/patients` com bearer token — deve responder `[]` na primeira execução
- `GET http://localhost:8080/v3/api-docs` — OpenAPI JSON
- `GET http://localhost:8080/swagger-ui/index.html` — Swagger UI

## Convenções de API (curto prazo)

### Paginação

Listagens paginadas usam:
- `page` (default `0`)
- `size` (default `20`, max `100`)
- `sort` (ex.: `updatedAt,desc`, `displayName,asc`)

Exemplo:

```bash
curl -H "Authorization: Bearer dev-ana" \
  "http://localhost:8080/api/patients?page=0&size=10&sort=updatedAt,desc&q=ana"
```

### Filtros

- `q`: filtro textual (hoje aplicado em `displayName` no endpoint de patients).

### Status codes

- `201`: criação com sucesso
- `400`: request inválida / validação
- `401`: não autenticado
- `403`: autenticado sem permissão
- `404`: recurso não encontrado (inclui recursos fora do owner)
- `409`: conflito/integridade

## Autenticação (JWT Resource Server)

- Endpoints de produto (`/api/patients`, `/api/consultations`, etc.) exigem **Bearer JWT**.
- Apenas `/api` (root) e `/actuator/**` estão públicos.
- O `ownerAccountId` agora é derivado do `sub` do token JWT (não vem mais do body no `POST /api/patients`).

Para validar tokens reais, configure uma das opções abaixo:

- `spring.security.oauth2.resourceserver.jwt.issuer-uri`, ou
- `spring.security.oauth2.resourceserver.jwt.jwk-set-uri`

Exemplo com variável de ambiente (issuer):

```bash
SPRING_SECURITY_OAUTH2_RESOURCESERVER_JWT_ISSUER_URI=https://seu-issuer
```

### Perfil local rápido: `dev-mock-jwt`

Para desenvolvimento local sem provedor externo, rode com:

```bash
SPRING_PROFILES_ACTIVE=dev-mock-jwt ./gradlew bootRun
```

Nesse perfil:
- qualquer bearer token é aceito;
- o `sub` (owner) é derivado do token:
  - `Bearer dev-ana` -> `sub = "ana"`
  - qualquer outro token -> `sub = "dev-user"`

Para evitar montar header manual, endpoint dev:

```bash
curl "http://localhost:8080/api/dev/token?sub=ana"
```

### Token real (futuro)

Quando conectar com IdP real:
- configure `SPRING_SECURITY_OAUTH2_RESOURCESERVER_JWT_ISSUER_URI` (ou `...JWK_SET_URI`)
- obtenha JWT no fluxo oficial do IdP
- o `sub` do token continuará sendo o owner lógico no Ambar Core

## Observabilidade mínima

- Todas as respostas incluem `X-Request-Id` (gerado automaticamente, ou reaproveitado se enviado no request).
- Logs de aplicação incluem o `requestId` para correlação.
- Actuator expõe `health` e `info`, além de liveness/readiness.

Exemplos:

```bash
curl -H "Authorization: Bearer dev-ana" http://localhost:8080/api/patients

curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer dev-ana" \
  -d '{"displayName":"Ana Silva"}'
```

## Perfil PostgreSQL (opcional)

Para usar Postgres em vez de H2:

1. **Run → Edit Configurations…** → selecione **AmbarCoreApplication**.
2. Em **Active profiles** (ou **Environment variables** / **VM options**, conforme a versão do IntelliJ), defina:
   - **Active profiles:** `postgres`  
   ou variáveis de ambiente:
   - `SPRING_PROFILES_ACTIVE=postgres`
   - `AMBAR_JDBC_URL=jdbc:postgresql://localhost:5432/ambar`
   - `AMBAR_JDBC_USER=ambar`
   - `AMBAR_JDBC_PASSWORD=ambar`
   - `SPRING_SECURITY_OAUTH2_RESOURCESERVER_JWT_ISSUER_URI=https://seu-issuer` (ou `...JWK_SET_URI`)

3. Crie o banco `ambar` (ou ajuste a URL). O **Flyway** aplica as migrações ao subir.

## Executar com Docker Compose (staging/lab)

Pré-requisitos:
- Docker + Docker Compose plugin (`docker compose`)

Guia completo para servidor Ubuntu:
- `docs/DEPLOY_SERVER.md`

### 1) Preparar variáveis de ambiente

Na raiz do `ambar-core`:

```bash
cp .env.example .env
```

Edite o `.env` (principalmente `POSTGRES_PASSWORD`).

> Padrão do `.env.example`:
> - `SPRING_PROFILES_ACTIVE=postgres,dev-mock-jwt`
> - isso permite usar PostgreSQL + JWT mock em ambiente de lab sem IdP externo.
> - `APP_CORS_ALLOWED_ORIGINS=http://localhost:5173`
> - múltiplas origens CORS: separar por vírgula (ex.: `http://localhost:5173,http://localhost:4173`)

### Opção rápida (script sequencial)

Para usar um fluxo tipo "instalação", execute:

```bash
./scripts/ambar.sh install
```

Esse comando:
- cria `.env` a partir de `.env.example` (se necessário)
- sobe `db` + `app` com build
- espera o healthcheck ficar `UP`

Comandos úteis do script:

```bash
./scripts/ambar.sh status
./scripts/ambar.sh logs app
./scripts/ambar.sh smoke
./scripts/ambar.sh down
./scripts/ambar.sh reset
```

### Seed de dados de desenvolvimento

Após subir a API, você pode criar um conjunto básico de dados (patient + consultation + symptom + record):

```bash
./scripts/seed-dev.sh
```

Variáveis opcionais:

```bash
API_BASE_URL=http://localhost:8080 TOKEN=dev-ana ./scripts/seed-dev.sh
```

Pré-requisitos do script:
- `curl`
- `python3`

### Coleção de integração (Postman)

Arquivos:
- `postman/ambar-core-local.postman_collection.json`
- `postman/ambar-core-local.postman_environment.json`

Fluxo recomendado:
1. Importar collection e environment.
2. Confirmar `baseUrl=http://localhost:8080` e `token=dev-ana`.
3. Executar requests na ordem para validar contrato.

### 2) Subir stack (app + postgres)

```bash
docker compose up -d --build
```

Isso sobe:
- `db` (PostgreSQL com volume persistente)
- `app` (Spring Boot em `:8080`)

No perfil default de lab (`postgres,dev-mock-jwt`), você pode testar endpoints protegidos com:

```bash
curl -H "Authorization: Bearer dev-ana" http://localhost:8080/api/patients
```

### 3) Verificar status

```bash
docker compose ps
docker compose logs -f app
docker compose logs -f db
```

### 4) Acessos

- App root: `http://localhost:8080` (redireciona para `/api`)
- Service info: `http://localhost:8080/api`
- Health: `http://localhost:8080/actuator/health`
- Postgres: `localhost:5432`

### 5) Parar stack

```bash
docker compose down
```

Para remover também o volume do banco:

```bash
docker compose down -v
```

### 6) Rebuild da aplicação

```bash
docker compose up -d --build app
```

## Executar testes no IntelliJ

- Clique com o botão direito na pasta `src/test/java` → **Run 'All Tests'**, ou
- Terminal: `./gradlew test`

## Problemas comuns

| Sintoma | O que fazer |
|--------|--------------|
| “Cannot find JDK 21” | Instale JDK 21 ou deixe o Gradle baixar via toolchain na primeira execução de `./gradlew test` / `bootRun`. |
| Porta 8080 em uso | Altere `server.port` em `src/main/resources/application.yml` ou pare o outro processo. |
| Gradle não sincroniza | **File → Invalidate Caches**, depois **Gradle** → ícone **Reload All Gradle Projects**. |
| `module not specified` ou `-cp <no module>` na configuração | Em **Build and run**, selecione **Java 21** no campo esquerdo e **`ambar-core.main`** no campo direito. |
| `401` em `/api/patients` mesmo com app no ar | Endpoint exige JWT; envie `Authorization: Bearer <token>` e configure `issuer-uri`/`jwk-set-uri`. |
| Abriu página `/login` no navegador | Use clientes HTTP com Bearer token; com a configuração atual, endpoints de produto são API-only e retornam `401` sem token. |
| App em Docker não sobe / fica em `Restarting (1)` | Rode `./scripts/ambar.sh logs app` e `./scripts/ambar.sh logs db`. Se a senha do Postgres mudou com volume já criado, execute `./scripts/ambar.sh reset` e `./scripts/ambar.sh install` (isso apaga os dados locais do volume). |
| Front em `localhost:5173` bloqueado por CORS | Ajuste `APP_CORS_ALLOWED_ORIGINS` no `.env` e recrie o app. |

---

Depois disso, podemos seguir com as próximas fases do backend (timeline, symptoms, auth, etc.).
