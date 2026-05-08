# Nexus: Distributed API Gateway

Nexus is a Spring Boot API gateway that demonstrates resilient request routing, configurable route management, observability, and CI automation.  
The project is structured to be production-ready and easy to extend with authentication, rate limiting, and service discovery.

## Tech Stack
- Java 21
- Spring Boot 4 (WebFlux, Validation, Actuator)
- Maven
- Jenkins (pipeline as code)
- GitHub Actions CI

## System Architecture
1. Client calls `GET /gateway/{service}/...`.
2. `GatewayController` captures all gateway traffic.
3. `RouteRegistryService` resolves the best matching route by path prefix.
4. `RequestForwardingService` forwards method, headers, query, and body to downstream service.
5. Response is streamed back to the client with status code and headers preserved.

See detailed architecture notes in `docs/architecture.md`.

## Project Structure
```text
src/main/java/com/yashshevkar/nexusgateway
├── config       # Route and HTTP client wiring
├── controller   # Gateway/admin/mock endpoints
├── domain       # Route definition model
└── service      # Route lookup and forwarding engine
```

## Quick Start
```bash
export JAVA_HOME="/Users/spartan/tools/jdk-21.0.11+10/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
./mvnw spring-boot:run
```

## Sample Requests
```bash
curl "http://localhost:8080/gateway/orders/health?tier=premium"
curl "http://localhost:8080/gateway/payments/health"
curl "http://localhost:8080/admin/routes"
```

## Testing
```bash
./mvnw clean test
```

## CI/CD Workflow
- Pull Requests and pushes to `main` run Maven test workflow in GitHub Actions.
- Jenkins pipeline performs checkout, test, and package stages.

See `docs/workflow.md` for branch strategy and release flow.
