# Carshering Service (Microservice Layout)

Проект перестроен на модульную микросервисную схему Maven:

- `api` — контрактный слой (интерфейсы REST API и DTO).
- `impl` — реализация сервиса и бизнес-логика.
- `helm/carshering-impl` — Helm chart для деплоя в Kubernetes.

## Технологии

- Java 25
- Maven (multi-module)
- Spring Boot (REST)
- Liquibase (миграции)
- Локализация (resource bundles)

## Сборка и тесты

```bash
./mvnw test
```

## Запуск сервиса

```bash
./mvnw -pl impl spring-boot:run
```

## REST API

- `GET /api/v1/cars`
- `GET /api/v1/cars/{locale}/{carId}`

Пример локали: `ru`, `en`.
