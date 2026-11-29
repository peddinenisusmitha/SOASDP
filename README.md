# SOASDP Microservices

A Spring microservices project demonstrating service discovery, API gateway routing, and PostgreSQL-backed domain services.

## Architecture

- **Eureka Server** - service discovery
- **API Gateway** - entry point and request routing
- **Profile Service** - profile data management
- **Job Service** - job data management
- **Application Service** - application data management
- **PostgreSQL** - persistent data store

## Services and Ports

| Service | Host port | Container port |
| --- | ---: | ---: |
| PostgreSQL | 5432 | 5432 |
| Eureka Server | 8761 | 8761 |
| API Gateway | 9000 | 7000 |
| Profile Service | 9001 | 7001 |
| Job Service | 9002 | 7002 |
| Application Service | 9003 | 7003 |

## Prerequisites

- Docker
- Docker Compose

## Run with Docker Compose

From the repository root:

```bash
docker compose up --build
```

Then open:

- Eureka dashboard: http://localhost:8761
- API Gateway: http://localhost:9000

Stop and remove the containers:

```bash
docker compose down
```

To also remove the PostgreSQL volume:

```bash
docker compose down -v
```

## Run an Individual Service

Each service directory contains a Maven project and Dockerfile. For example:

```bash
cd EurekaServer
./mvnw spring-boot:run
```

Use the same approach for `APIGateway`, `ProfileService`, `JobService`, and `ApplicationService`, provided their required dependencies and configuration are available.

## Project Structure

```text
SOASDP/
├── APIGateway/
├── ApplicationService/
├── EurekaServer/
├── JobService/
├── ProfileService/
└── docker-compose.yml
```

## Database Configuration

Docker Compose creates a PostgreSQL database named `projectdb` with:

- Username: `postgres`
- Password: `docker`
- Host port: `5432`
