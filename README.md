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

- **Swagger UI:** [http://localhost:8080/api-docs](http://localhost:8080/api-docs)

## Usage

### API Endpoints

As for all dept44 services, the paths are prefixed with a municipality id. The base URL (`apiUrl` in the Eltariff catalogue) is therefore `<host>/{municipalityId}`, e.g. `http://localhost:8080/2281`.

| Method |                Path                |                      Description                       |       Status        |
|--------|------------------------------------|--------------------------------------------------------|---------------------|
| GET    | `/{municipalityId}/info`           | Information about the API implementation (`info.json`) | Implemented         |
| GET    | `/{municipalityId}/tariffs`        | All tariffs and calendar patterns (`tariffs.json`)     | Implemented         |
| GET    | `/{municipalityId}/tariffs/{id}`   | A single tariff, read from `tariffs.json`              | Implemented         |
| POST   | `/{municipalityId}/tariffs/search` | Search tariffs by metering point id                    | 501 Not Implemented |
| GET    | `/{municipalityId}/prices`         | Calculated prices for a price component                | 501 Not Implemented |

All responses, including errors, are UTF-8 encoded JSON with `Content-Type: application/json`. Errors on the Eltariff endpoints use the `ProblemDetails` format of the specification, e.g.

```json
{
  "status": 501,
  "title": "Not Implemented",
  "detail": "The request method is not yet implemented on this server.",
  "instance": "/2281/prices"
}
```

Responses carry `Access-Control-Allow-Origin: *` (for browser based clients) and `Cache-Control: max-age=3600, public`.

### Example Requests

```bash
curl http://localhost:8080/2281/info
curl http://localhost:8080/2281/tariffs
curl http://localhost:8080/2281/tariffs/a8855fe8-775d-5041-beae-5aeb0ddfdd34
curl -i -X POST -H "Content-Type: application/json" -d '{"meteringPointIds":["735999109000000006"]}' http://localhost:8080/2281/tariffs/search
curl -i http://localhost:8080/2281/prices
```

## Tariff Data

|                  File                  |                                                                                     Description                                                                                     |
|----------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `src/main/resources/data/info.json`    | Served on `/info`. Update `tariffDataLastUpdated` whenever the tariff data changes.                                                                                                 |
| `src/main/resources/data/tariffs.json` | Served on `/tariffs` and `/tariffs/{id}`. 11 tariffs (9 consumption, 2 production) and one calendar pattern.                                                                        |
| `catalogue/katalog.json`               | Catalogue entry, not served by the service. Sent separately to the catalogue operator. Replace the placeholders `FYLL_I_BAS_URL` and `FYLL_I_URL_ELLER_E-POST` before registration. |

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

## Contributing

Contributions are welcome! Please see [CONTRIBUTING.md](https://github.com/Sundsvallskommun/.github/blob/main/.github/CONTRIBUTING.md) for guidelines.

## License

This project is licensed under the [MIT License](LICENSE).
