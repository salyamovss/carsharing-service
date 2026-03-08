# Carshering Service (Microservice Layout)

Проект разделен на модули Maven:

- `api` — контрактный слой (REST интерфейсы и DTO).
- `impl` — реализация сервиса и бизнес-логика.
- `localization` — локализация и сервис сообщений.
- `liquibase` — миграции базы данных.
- `helm/carshering-impl` — Helm chart для деплоя.
Проект перестроен на модульную микросервисную схему Maven:

- `api` — контрактный слой (интерфейсы REST API и DTO).
- `impl` — реализация сервиса и бизнес-логика.
- `helm/carshering-impl` — Helm chart для деплоя в Kubernetes.

## Технологии

- Java 25
- Maven (multi-module)
- Spring Boot
- Liquibase
- i18n (resource bundles)
- Spring Boot (REST)
- Локализация (resource bundles)

## Сборка и тесты

```bash
./mvnw test
```

## Запуск сервиса

```bash
./mvnw -pl impl spring-boot:run
```

## API

- `GET /api/v1/cars`
- `GET /api/v1/cars/{locale}/{carId}`
## REST API

- `GET /api/v1/cars`
- `GET /api/v1/cars/{locale}/{carId}`

Пример локали: `ru`, `en`.
