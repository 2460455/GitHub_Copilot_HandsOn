
# FSE Algorithms Suite (Java/.NET) — End-to-End Projects

This repository contains **five** end-to-end mini-projects aligned to Java/.NET Full Stack Engineer tracks:

1. **Temperature Converter** — Convert between Celsius, Fahrenheit, Kelvin.
2. **All-Pairs Shortest Paths (Floyd–Warshall)** — Compute shortest paths for all node pairs.
3. **Single-Source Shortest Paths (Dijkstra)** — Compute shortest paths from a source.
4. **Binary Search** — Find an element index in a sorted array.
5. **Topological Sort** — Order nodes in a DAG; detect cycles.

Each project includes:
- **Microservices**: Spring Boot (Java) and ASP.NET Core (.NET).
- **Unit Tests**: JUnit 5 + Mockito (Java) / NUnit + Moq (.NET).
- **Code Quality**: `.editorconfig`, Checkstyle, JaCoCo coverage.
- **SonarQube**: `sonar-project.properties` and CI hooks.
- **Client**: Minimal HTML/JS frontend.
- **CI/CD**: GitHub Actions workflows for Java & .NET.

## Quick Start
- Clone the repo and open any project folder (e.g., `temperature-converter`).
- Start the Java service: `cd server-java && mvn spring-boot:run` (port 8080).
- Or start the .NET service: `cd server-dotnet && dotnet run` (port 8080).
- Open the client: `client/index.html`.

## API Reference & Examples
### 1) Temperature Converter
- **GET** `/api/temperature/convert?value=0&from=C&to=F` → `{"input":0,"from":"C","to":"F","output":32}`

### 2) Floyd–Warshall (All-Pairs)
- **POST** `/api/floyd/compute`
  **Body:**
  ```json
  { "matrix": [[0,3,1e300],[1e300,0,1],[1e300,1e300,0]] }
  ```
  Use a very large number to represent INF in JSON (the Java service uses Double.POSITIVE_INFINITY when constructing the matrix).

### 3) Dijkstra (Single-Source)
- **POST** `/api/dijkstra/compute`
  **Body:**
  ```json
  {
    "nodes": ["A","B","C"],
    "edges": [ {"from":"A","to":"B","weight":2}, {"from":"B","to":"C","weight":3} ],
    "source": "A"
  }
  ```

### 4) Binary Search
- **POST** `/api/binary/search`
  **Body:** `{ "array": [1,3,5,7,9], "target": 7 }`
  **Response:** `{ "index": 3 }`

### 5) Topological Sort
- **POST** `/api/toposort/sort`
  **Body:**
  ```json
  { "nodes": ["A","B","C"], "edges": [["A","B"],["B","C"]] }
  ```
  **Response:** `{ "order": ["A","B","C"], "hasCycle": false }`

## Unit Testing
- Java tests live under `src/test/java/...`. Run `mvn test`.
- .NET tests (where provided) under `server-dotnet/Tests`. Run `dotnet test`.

## SonarQube Setup
1. **Server:** Install SonarQube (or use SonarCloud).
2. **Token:** Create a token and add to GitHub repo secrets as `SONAR_TOKEN`. Add `SONAR_HOST_URL` if self-hosted.
3. **Java:** Each `server-java` has `sonar-project.properties`. Update `sonar.projectKey` and `sonar.projectName`.
4. **.NET:** Use SonarScanner for MSBuild: `dotnet tool install --global dotnet-sonarscanner` and invoke in CI.

## CI/CD
- Workflows in `.github/workflows`:
  - `ci-java.yml`: builds and tests all Java services; runs Sonar scan when secrets present.
  - `ci-dotnet.yml`: builds and tests all .NET services.

## Code Quality Standards
- Follow naming conventions, meaningful variables, small functions, pure logic in services.
- Keep controllers thin; business logic in service classes.
- Maintain unit test coverage with key happy-path and edge cases.
- Use `.editorconfig` and Checkstyle to enforce formatting and style.

## Folder Structure
```
/temperature-converter
  /server-java
  /server-dotnet
  /client
/floyd-warshall
/dijkstra
/binary-search
/topological-sort
/.github/workflows
```

## Notes
- Ports and CORS: Client expects API at `http://localhost:8080`. Update client JS if you change ports.
- This repo contains starter implementations for Java services for all five projects; .NET examples are provided for the temperature converter and can be extended similarly.


---

## Detailed Guides

### Prerequisites
- **Java:** JDK 17+, Maven 3.9+, Docker (optional).
- **.NET:** .NET SDK 8+, Docker (optional).
- **Quality Tools:** Checkstyle (Java), SonarScanner CLI (optional), dotnet-sonarscanner (optional).

### Local Development Workflow (Java)
1. Navigate to any project (e.g., `temperature-converter/server-java`).
2. Code in `src/main/java/...`. Keep logic in `*Service.java`, expose endpoints via `*Controller.java`.
3. Run `mvn spring-boot:run` to start the service on port 8080.
4. Run unit tests: `mvn test`.
5. See coverage: after tests, open `target/site/jacoco/index.html`.
6. Lint: integrate Checkstyle: `mvn checkstyle:check` (configure rules in `checkstyle.xml`).

### Local Development Workflow (.NET)
1. Navigate to `server-dotnet` for any project.
2. Run `dotnet run` to start on port 8080.
3. Run tests (where provided): `dotnet test`.
4. Add more endpoints following the minimal API pattern in `Program.cs`.

### Using Mockito (Java)
- Example controller test using Mockito is included in `temperature-converter/server-java/src/test/.../TemperatureControllerTest.java`:
  ```java
  TemperatureService mockSvc = Mockito.mock(TemperatureService.class);
  Mockito.when(mockSvc.convert(100, "C", "F")).thenReturn(212.0);
  TemperatureController ctrl = new TemperatureController(mockSvc);
  var resp = ctrl.convert(100, "C", "F");
  Mockito.verify(mockSvc).convert(100, "C", "F");
  ```

### Using Moq (.NET)
- Add an interface (e.g., `ITemperatureService`) and mock it in tests:
  ```csharp
  var mock = new Moq.Mock<ITemperatureService>();
  mock.Setup(s => s.Convert(100, "C", "F")).Returns(212.0);
  Assert.That(mock.Object.Convert(100, "C", "F"), Is.EqualTo(212.0));
  ```

### SonarQube / SonarCloud
**Java (CLI):**
1. Install scanner: `brew install sonar-scanner` (macOS) or download CLI.
2. Update `sonar-project.properties` in each `server-java`:
   ```
   sonar.projectKey=<unique-key>
   sonar.projectName=<Readable Name>
   sonar.sources=src/main/java
   sonar.tests=src/test/java
   sonar.java.binaries=target/classes
   ```
3. Run: `sonar-scanner -Dsonar.login=$SONAR_TOKEN -Dsonar.host.url=$SONAR_HOST_URL`.

**.NET (MSBuild):**
1. Install tool: `dotnet tool install --global dotnet-sonarscanner`.
2. In CI or locally:
   ```bash
   dotnet-sonarscanner begin /k:"<key>" /d:sonar.host.url="${SONAR_HOST_URL}" /d:sonar.login="${SONAR_TOKEN}"
   dotnet build
   dotnet test
   dotnet-sonarscanner end /d:sonar.login="${SONAR_TOKEN}"
   ```

### GitHub Actions CI
- `ci-java.yml`
  - Checks out code, sets up Temurin JDK 17, builds each `server-java` module (`mvn verify`).
  - Publishes JaCoCo coverage.
  - Optionally runs Sonar scan when `SONAR_TOKEN` & `SONAR_HOST_URL` secrets are present.
- `ci-dotnet.yml`
  - Sets up .NET 8 SDK.
  - Restores, builds, and tests each `server-dotnet` project.

### API Design Guidelines
- Keep endpoints simple and pure.
- Validate inputs and return clear error messages (`400 Bad Request` for invalid payloads).
- Prefer immutable request/response records (Java) and DTOs.
- Add versioning via path (`/api/v1/...`) as you evolve.

### Extending the Clients
- Replace the static HTML client with a React/Angular app if desired.
- Configure CORS on the servers (`spring.web.cors` or `app.UseCors(...)`).

### Docker Compose (optional)
Combine services and client using a `docker-compose.yml`:
```yaml
version: '3.8'
services:
  temp-java:
    build: ./temperature-converter/server-java
    ports: ["8080:8080"]
  client:
    image: nginx:alpine
    volumes:
      - ./temperature-converter/client:/usr/share/nginx/html:ro
    ports: ["8081:80"]
```

### Project Upload to GitHub
1. Create a new repo on GitHub (e.g., `fse-algorithms-suite`).
2. Initialize: `git init && git add . && git commit -m "Initial commit: five projects"`.
3. Add remote: `git remote add origin https://github.com/<you>/fse-algorithms-suite.git`.
4. Push: `git branch -M main && git push -u origin main`.

---
