# Temperature Converter (Java/.NET Microservices + Client)

**Description:** Convert temperatures between Celsius, Fahrenheit, and Kelvin.

## Architecture
- **Server (Java):** Spring Boot REST API exposing endpoints under `/api/...`.
- **Server (.NET):** ASP.NET Core minimal API (Net 8) mirroring endpoints.
- **Client:** Simple HTML/JS page calling the API(s).
- **Quality:** Unit tests (JUnit 5 / NUnit), code style via `.editorconfig` & Checkstyle, coverage via JaCoCo.
- **CI/CD:** GitHub Actions workflows for build, test, and optional SonarQube scan.

## How to Run (Java)
1. Install JDK 17 and Maven.
2. `cd server-java`
3. `mvn spring-boot:run`
4. API base: `http://localhost:8080`

## How to Run (.NET)
1. Install .NET SDK 8.
2. `cd server-dotnet`
3. `dotnet run`
4. API base: `http://localhost:8080`

## Client
1. Open `client/index.html` in your browser.
2. Ensure corresponding server is running at `http://localhost:8080`.

## Testing
- Java: `mvn test` inside `server-java`.
- .NET: `dotnet test` inside `server-dotnet/Tests` (where provided).

## SonarQube Integration (optional)
- Provide `SONAR_HOST_URL` and `SONAR_TOKEN` as GitHub Actions secrets.
- Each `server-java` includes `sonar-project.properties`. Update `sonar.projectKey` unique per project.
- For .NET, integrate SonarScanner for MSBuild in your solution and run in CI.

## Docker
- Java: `docker build -t temperature-converter-java:latest server-java` then `docker run -p 8080:8080 temperature-converter-java:latest`.
- .NET: `docker build -t temperature-converter-dotnet:latest server-dotnet` then `docker run -p 8080:8080 temperature-converter-dotnet:latest`.

## API Examples
See the root README for request/response examples per project.
