# Shipment Profitability

Develop a REST API for financial management of freight transportation, 
allowing the recording of revenue and operational costs per shipment, 
and calculating the profit or loss of the operation.

## 📋 Regarding the challenge

Brief description of the proposed challenge

> - **Revenue Registration:** Recording of customer receipts per shipment.
> - **Cost Registration:** Recording of operational costs and additional service costs.
> - **Profit/Loss Calculation:** Processing of the difference between revenue and total costs (`Profit/Loss = Income - Total Costs`).
> - **Persistence and Display:** Storing the result in a database and making the consolidated data available for display.

## 🛠️ Technologies

- **Language:** Java 17
- **Framework:** Spring Boot 3.x (Spring Web, Spring Data JPA)
- **Database:** H2 Database (In-Memory)
- **API Documentation:** OpenAPI 3 / Swagger UI
- **Dependency Manager:** Maven / Gradle
- **Version Control**: Git
- **Testing:** JUnit 5, Mockito

## 📋 Prerequisites

Make sure the following tools are installed:

```text
Java 17+
Maven 3.9+
Git
```

Check the installed versions:

```bash
java -version
mvn -version
git --version
```

## 🚀 Running the Application

Clone the repository:

```bash
git clone https://github.com/adrianovidal/ShipmentProfit.git
cd ShipmentProfit
```

Run the application:

```bash
mvn spring-boot:run
```

Alternatively, build the application:

```bash
mvn clean package
```

Then run the generated JAR:

```bash
java -jar target/<application-name>.jar
```

The application will be available at:

```text
http://localhost:8080
```

## 🗄️ H2 Database

The project uses the H2 in-memory database for local development and testing.

The H2 Console is available at:

```text
http://localhost:8080/h2-console
```

Default configuration:

```text
JDBC URL: jdbc:h2:mem:profitdb
User: sa
Password:
```

> The actual configuration may vary depending on the `application.yml` or `application.properties` file.

## 📚 Swagger / OpenAPI

The API documentation is available through Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

Or, depending on the Springdoc configuration:

```text
http://localhost:8080/swagger-ui/index.html
```

The OpenAPI specification is available at:

```text
http://localhost:8080/v3/api-docs
```

## 🧪 Tests

Run all tests:

```bash
mvn test
```

Run the complete build and verification:

```bash
mvn clean verify
```

The project should include automated tests covering the main business rules and application components.

## 🐳 Docker & Testcontainers (Component tests)

Component tests in the `comp-test` profile use Testcontainers with PostgreSQL. To run those tests locally you need a Docker daemon available on your machine (for Windows, Docker Desktop is recommended).

Prerequisites:

```text
Docker Desktop (Windows) or Docker Engine (Linux/Mac)
Docker daemon running
```

Check Docker is available:

```bash
docker version
docker info
```

Run the component test (Windows PowerShell):

```powershell
# run a single component test
.\mvnw.cmd -Dtest="com.dachser.calculator.profit.component.ShipmentControllerCompTest" test

# run all tests (includes component tests)
.\mvnw.cmd test
```

Notes:
- If you cannot run Docker locally, you can run the tests in CI (GitHub Actions/GitLab) which provides Docker.
- Alternatively, you can run a local Postgres instance and adjust `spring.datasource.*` properties to point to it (the test setup relies on `comp-test` profile and Testcontainers by default).

## 📁 Project Structure

```text
src
└── main
│   ├── api
│   ├── application
│   ├── domain
│   ├── infrastructure
└── test 
```
## 📦 Main Dependencies

The project uses the following main dependencies:

* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* Springdoc OpenAPI
* Lombok
* JUnit 5
* Mockito

Dependency versions should preferably be managed through **Spring Boot dependency management**.
