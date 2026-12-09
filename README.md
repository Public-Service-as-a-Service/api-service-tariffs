# Tariffs

_The service publishes grid tariffs according to the open [Eltariff API specification](https://github.com/RI-SE/Eltariff-API) (API version 0.4.0). The tariff data is static and read from JSON files that are checked in to this repository; no database is used._

The data in this repository is example data for Sundsvall Elnät AB, based on the descriptions in the RISE delivery package (README, TARIFFBESKRIVNING and GUIDE-TARIFFS-JSON). It validates against the JSON schemas of the specification.

## Getting Started

### Prerequisites

- **Java 25 or higher**
- **Maven**
- **Git**

### Installation

1. **Clone the repository:**

```bash
git clone https://github.com/Public-Service-as-a-Service/api-service-tariffs.git
cd api-service-tariffs
```

2. **Build and run the application:**

```bash
mvn spring-boot:run
```

or build a jar and run it:

```bash
mvn package
java -jar target/api-service-tariffs-1.0.jar
```

The service starts on port 8080. No further configuration is needed, the data files are packaged with the application.

## Dependencies

This microservice has no dependencies to other services.

## API Documentation

Access the API documentation via Swagger UI:

- **Swagger UI:** [http://localhost:8080/api/swagger-ui/index.html](http://localhost:8080/api/swagger-ui/index.html)
- **OpenAPI specification:** [http://localhost:8080/api/api-docs](http://localhost:8080/api/api-docs)

## Usage

### API Endpoints

Unlike most dept44 services, the paths have no municipality id. They follow the Eltariff specification, and the service runs under the context path `/api`. The base URL (`apiUrl` in the Eltariff catalogue) is therefore `<host>/api`, e.g. `http://localhost:8080/api`. The paths below are relative to it.

| Method |       Path        |                      Description                       |       Status        |
|--------|-------------------|--------------------------------------------------------|---------------------|
| GET    | `/info`           | Information about the API implementation (`info.json`) | Implemented         |
| GET    | `/tariffs`        | All tariffs and calendar patterns (`tariffs.json`)     | Implemented         |
| GET    | `/tariffs/{id}`   | A single tariff, read from `tariffs.json`              | Implemented         |
| POST   | `/tariffs/search` | Search tariffs by metering point id                    | 501 Not Implemented |
| GET    | `/prices`         | Calculated prices for a price component                | 501 Not Implemented |

All responses, including errors, are UTF-8 encoded JSON with `Content-Type: application/json`. Errors on the Eltariff endpoints use the `ProblemDetails` format of the specification, e.g.

```json
{
  "status": 501,
  "title": "Not Implemented",
  "detail": "The request method is not yet implemented on this server.",
  "instance": "/api/prices"
}
```

Responses carry `Access-Control-Allow-Origin: *` (for browser based clients) and `Cache-Control: max-age=3600, public`.

### Example Requests

```bash
curl http://localhost:8080/api/info
curl http://localhost:8080/api/tariffs
curl http://localhost:8080/api/tariffs/90ca9717-5c08-52ee-988f-65a225067623
curl -i -X POST -H "Content-Type: application/json" -d '{"meteringPointIds":["735999109000000006"]}' http://localhost:8080/api/tariffs/search
curl -i http://localhost:8080/api/prices
```

## Tariff Data

|                  File                  |                                                                          Description                                                                          |
|----------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `src/main/resources/data/info.json`    | Served on `/info`. Update `tariffDataLastUpdated` whenever the tariff data changes.                                                                           |
| `src/main/resources/data/tariffs.json` | Served on `/tariffs` and `/tariffs/{id}`. 11 tariffs (9 consumption, 2 production) and one calendar pattern.                                                  |
| `catalogue/katalog.json`               | Catalogue entry, not served by the service. Sent separately to the catalogue operator. Replace the placeholder `FYLL_I_URL_ELLER_E-POST` before registration. |

The files are read and validated once at startup (unknown properties, duplicated tariff ids and missing lists make the application fail to start), so an invalid data file is never published. To update the tariffs, edit the JSON files, run the tests and deploy a new version.

## Configuration

The locations of the data files can be overridden, e.g. to use files mounted in a container instead of the files packaged with the application. Any Spring resource location is supported.

```yaml
tariff-data:
  info-location: classpath:data/info.json
  tariffs-location: classpath:data/tariffs.json
```

Example:

```bash
java -jar target/api-service-tariffs-1.0.jar --tariff-data.tariffs-location=file:/data/tariffs.json
```

- **Server Port:**

```yaml
server:
  port: 8080
```

## Deployment

`deploy/docker-compose.yml` runs the published image as the container `api-service-tariffs` on the Docker network `tariffs`. It publishes no ports. A reverse proxy on the same host terminates TLS and forwards to `http://api-service-tariffs:8080`, and it joins `tariffs` as an external network to reach the container.

The compose file limits the actuator endpoints to `health`. dept44 exposes all of them by default, among them `env`, `loggers` and `refresh`. The service runs under `/api`, so they end up under `/api/actuator`, and the nginx example below blocks that path as well.

1. Run the "Call Build and Push Image" workflow on `main`. It publishes `ghcr.io/public-service-as-a-service/api-service-tariffs` with the tags `<version>` and `latest`. Only runs on `main` update `latest`, which is the tag the compose file uses. The package has to be public, otherwise log in with `docker login ghcr.io` on the host first.
2. Copy `deploy/docker-compose.yml` to the host and start it. This also creates the `tariffs` network:

```bash
docker compose up -d
```

3. Route the domain to the service in the proxy. The service already serves everything under `/api`, so the proxy forwards `/api/` unchanged. An nginx example, which also sends the base URL itself to Swagger UI:

```nginx
server {
  listen 443 ssl;
  server_name tariffs.example.com;

  ssl_certificate     /etc/nginx/certs/tariffs/tariffs.example.com.pem;
  ssl_certificate_key /etc/nginx/certs/tariffs/tariffs.example.com.key;

  # Resolve the name per request, so nginx starts even when the service is down
  resolver 127.0.0.11 valid=10s;

  location = /api {
    return 302 /api/swagger-ui/index.html;
  }

  location = /api/ {
    return 302 /api/swagger-ui/index.html;
  }

  # Keep the actuator endpoints internal
  location /api/actuator {
    return 404;
  }

  location /api/ {
    set $upstream_tariffs http://api-service-tariffs:8080;
    proxy_pass $upstream_tariffs;
    proxy_set_header Host $host;
    proxy_set_header X-Forwarded-Proto https;
    proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
  }

  location / {
    return 404;
  }
}
```

To publish new tariff data, merge the change, run the workflow again and pull the new image on the host:

```bash
docker compose pull && docker compose up -d
```

## Contributing

Contributions are welcome! Please see [CONTRIBUTING.md](https://github.com/Sundsvallskommun/.github/blob/main/.github/CONTRIBUTING.md) for guidelines.

## License

This project is licensed under the [MIT License](LICENSE).
