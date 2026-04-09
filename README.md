# Run Temp Convertor

Simple Spring Boot application on Java 17 that converts speed from kilometers per hour to minutes per kilometer.

## Technologies

- Java 17
- Spring Boot
- Maven
- springdoc-openapi
- Docker

## Endpoints

### 1. Check service status

`GET /api/speeds/ping`

Example response:

```json
{
  "status": "OK",
  "message": "Service is running."
}
```

### 2. Convert speed with query param

`GET /api/speeds/convert?kmh=12`

Example response:

```json
{
  "kmh": 12,
  "minutesPerKm": 5.00
}
```

### 3. Convert speed with request body

`POST /api/speeds/convert`

Request body:

```json
{
  "kmh": 10
}
```

Example response:

```json
{
  "kmh": 10,
  "minutesPerKm": 6.00
}
```

## Swagger UI

After app start Swagger UI is available here:

`http://localhost:4317/swagger-ui.html`

## Run locally

```bash
mvn spring-boot:run
```

## Build jar

```bash
mvn clean package
```

## Run with Docker

Build image:

```bash
docker build -t run-temp-convertor .
```

Run container:

```bash
docker run -p 4317:4317 run-temp-convertor
```
