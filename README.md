# ASI Card Market Microservices

Academic microservices project built around a collectible-card marketplace and game prototype.

The goal was to split a card-market application into several Spring Boot services, connect them through HTTP calls, and expose a static web UI through a reverse proxy.

## Architecture

![Microservices architecture](archi_microservices.png)

## Services

- `UserMicroservice`: users, authentication-facing user data, wallet and owned cards.
- `CardMicroservice`: card catalog and card generation endpoints.
- `MarketMicroservice`: buy/sell workflows between users and cards.
- `RoomMicroservice`: room skeleton for the game workflow.
- `AuthMicroservice`: authentication and registration support.
- `StaticAPP` / `Apache`: static UI and reverse proxy layer.

## Tech Stack

- Java 17
- Spring Boot
- Maven
- H2 in-memory databases
- Docker Compose
- Apache HTTPD reverse proxy

## Run With Docker

```bash
docker compose up --build
```

The reverse proxy is exposed on `http://localhost:8000`.

## Validate Locally

Run each microservice test suite:

```bash
for service in UserMicroservice CardMicroservice MarketMicroservice RoomMicroservice AuthMicroservice; do
  (cd "$service" && mvn test)
done
```

> Note: if Maven/Surefire fails with classpath errors from a local path containing `:`, move the repository to a path without `:` or run the checks from a temporary copy.

## Project Status

This is an academic project archive. The main microservices compile and the test suites pass after cleanup. Some gameplay features were intentionally left incomplete in the original coursework scope, especially the full room/game flow and parts of the market-to-user integration.
