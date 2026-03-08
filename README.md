# Carshering Service (Microservice Layout)

Проект разделен на модули Maven:

- `api` — контрактный слой (REST интерфейсы и DTO).
- `impl` — реализация сервиса и бизнес-логика.
- `localization` — локализация и сервис сообщений.
- `liquibase` — миграции базы данных.
- `helm/carshering-impl` — Helm chart для деплоя.

## Технологии

- Java 25
- Maven (multi-module)
- Spring Boot
- Liquibase
- i18n (resource bundles)

## Сборка и тесты

```bash
./mvnw test
```

## Запуск

```bash
./mvnw -pl impl spring-boot:run
```

## API

- `GET /api/v1/cars`
- `GET /api/v1/cars/{locale}/{carId}`
