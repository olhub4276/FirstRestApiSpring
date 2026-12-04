# FirstRestApiSpring

A Spring Boot REST API for creating, reading, updating, and deleting products. The application uses Spring Data JPA with an in-memory H2 database.

## Preview

![Swagger UI](docs/images/swagger.png)

## Requirements

- Java 17 or newer (the project targets Java 17)
- No separate Maven installation is needed; use the included Maven Wrapper

Make sure `JAVA_HOME` points to a JDK, not a JRE. For example, on Windows:

```powershell
$env:JAVA_HOME = "C:\path\to\jdk-17"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
```

## Run the application

From the project root:

```powershell
.\mvnw.cmd spring-boot:run
```

The API is available at `http://localhost:8080`.

To run the tests:

```powershell
.\mvnw.cmd test
```

On macOS or Linux, use `./mvnw` instead of `.\mvnw.cmd`.

## API

All product endpoints use the `/api/v1/products` base path. Product JSON has an `id` and a `name`.

| Method | Path | Description | Success status |
| --- | --- | --- | --- |
| `POST` | `/api/v1/products` | Create a product | `201 Created` |
| `GET` | `/api/v1/products` | List all products | `200 OK` |
| `GET` | `/api/v1/products/{id}` | Get a product by ID | `200 OK` |
| `PUT` | `/api/v1/products/{id}` | Update a product | `200 OK` |
| `DELETE` | `/api/v1/products/{id}` | Delete a product | `204 No Content` |

Example: create a product

```http
POST /api/v1/products
Content-Type: application/json

{"name":"Notebook"}
```

Example response:

```json
{
    "id": 1,
    "name": "Notebook"
}
```

Example: update a product

```http
PUT /api/v1/products/1
Content-Type: application/json

{
    "id": 1,
    "name": "Plain notebook"
}
```

Requests for a product ID that does not exist return `404 Not Found`.

## API documentation and database console

With the application running:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- H2 console: `http://localhost:8080/console/`

The database is in memory (`jdbc:h2:mem:testdb`), so its data is cleared when the application stops.