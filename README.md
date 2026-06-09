# Gerência de Leitos

API REST para gerenciamento de leitos de um hospital: internar pacientes, desocupar,
transferir e consultar a ocupação dos leitos.

## Tecnologias

- **Java 21**
- **Spring Boot 4** (Web MVC + Spring Data JDBC)
- **PostgreSQL 16** (via Docker)
- **springdoc-openapi** (Swagger UI)
- **Lombok** (nas entidades) e **Bean Validation** (nos DTOs)

## Pré-requisitos

- JDK 21 instalado (`java -version`)
- Docker + Docker Compose
- O projeto usa o **Maven Wrapper** (`mvnw`/`mvnw.cmd`)

## Como executar

### 1. Subir o banco de dados

O `docker-compose.yml` sobe um PostgreSQL já configurado (usuário `postgres`,
senha `postgres`, banco `upflow`, porta `5432`):

```bash
docker compose up -d
```

### 2. Criar as tabelas e popular os dados

O DDL e a carga inicial ficam em `src/main/java/com/upflow/gerencia_leito/scripts/`.
Rode os dois scripts contra o banco (o container se chama `upflow`):

**Windows (PowerShell):**
```powershell
Get-Content src/main/java/com/upflow/gerencia_leito/scripts/CRIA_TABELAS.sql  | docker exec -i upflow psql -U postgres -d upflow
Get-Content src/main/java/com/upflow/gerencia_leito/scripts/POPULA_TABELA.sql | docker exec -i upflow psql -U postgres -d upflow
```

**Linux / macOS (bash):**
```bash
docker exec -i upflow psql -U postgres -d upflow < src/main/java/com/upflow/gerencia_leito/scripts/CRIA_TABELAS.sql
docker exec -i upflow psql -U postgres -d upflow < src/main/java/com/upflow/gerencia_leito/scripts/POPULA_TABELA.sql
```

### 3. Rodar a aplicação

**Windows:**
```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
./mvnw spring-boot:run
```

A aplicação sobe em **http://localhost:8080**.

## Documentação interativa (Swagger)

Com a aplicação no ar:

- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **OpenAPI (JSON):** http://localhost:8080/v3/api-docs

## Endpoints

| Operação | Método | Rota | Corpo |
|---|---|---|---|
| Listar leitos com status | `GET` | `/api/leitos` | — |
| Status de ocupação de um leito | `GET` | `/api/leitos/{id}` | — |
| Incluir paciente em um leito | `POST` | `/api/leitos/{id}/ocupacao` | `{ "nome", "cpf" }` |
| Desocupar um leito | `DELETE` | `/api/leitos/{id}/ocupacao` | — |
| Transferir paciente | `POST` | `/api/leitos/transferencias` | `{ "cpf", "leitoDestinoId" }` |
| Descobrir leito por CPF | `GET` | `/api/pacientes/{cpf}/leito` | — |

### Regras de negócio

- Um mesmo paciente não pode estar em mais de um leito ao mesmo tempo.
- Cada leito só pode ter um paciente por vez.

Ambas as regras são garantidas também no banco pela constraint `UNIQUE` em
`leito.paciente_id`.

### Códigos de resposta

- `200` sucesso · `201` criado
- `400` dados inválidos
- `404` leito/paciente não encontrado
- `409` violação de regra de negócio
