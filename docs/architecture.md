# Architecture Overview

## Design Goals
- Route high-volume traffic through a single ingress layer.
- Keep route logic declarative and configuration-driven.
- Preserve original request semantics while forwarding.
- Keep observability and deployment concerns first-class.

## Core Components

### `GatewayRoutesProperties`
Binds route entries from `application.properties` so route changes can happen without code-level rewrites.

### `RouteRegistryService`
- Stores route definitions sorted by longest prefix first.
- Resolves route ownership for an incoming path.
- Computes downstream path rewrites (strip-prefix support).

### `RequestForwardingService`
- Builds target URI with path and query string.
- Forwards HTTP method, headers, and body with WebClient.
- Mirrors downstream response status and payload.

### `GatewayController`
Catch-all entrypoint for `/gateway/**` traffic.

### `AdminRouteController`
Operational endpoint for inspecting currently loaded route configuration.

## Extensibility Plan
- Add JWT validation as a pre-forward filter.
- Add Redis-backed rate limiting middleware.
- Add service discovery integrations (Eureka/Consul/K8s DNS).
- Add circuit breaker and retry policy (Resilience4j).
