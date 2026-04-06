# order-inventory-control-tower

Production-grade full-stack control tower using Spring Boot + Gradle + React (no JHipster).

## What is included
- Hexagonal backend with clean domain/application/adapter boundaries.
- Inventory reconciliation engine for Oracle vs OCI.
- Order lifecycle lookup workflow for SFOM.
- Configuration and health dashboard APIs.
- REST and MCP tool endpoints in the same Spring Boot server.
- JWT role-based authorization (VIEWER, OPERATOR, ADMIN).
- Observability hooks: correlation IDs and Micrometer metrics.
- React TypeScript light-themed operational dashboard.

## Backend architecture
Base package: `com.gamestop.order.inventory.controltower`

Packages:
- `domain.inventory`
- `domain.order`
- `application.inventory`
- `application.order`
- `application.sync`
- `application.config`
- `adapter.in.web`
- `adapter.in.mcp`
- `adapter.out.oracle`
- `adapter.out.oci`
- `adapter.out.sfom`
- `adapter.out.kafka`
- `shared`

## API surface
### Inventory
- `GET /api/inventory/locations`
- `GET /api/inventory/reconciliation`
- `POST /api/inventory/reconciliation/check`
- `POST /api/inventory/reconciliation/{locationId}/sync`
- `POST /api/inventory/reconciliation/sync/stale`

### Orders
- `GET /api/orders/query`
- `GET /api/orders/{orderNumber}`
- `GET /api/orders/fulfillment/{foNumber}`

### Configuration + Health
- `GET /api/configuration`
- `PUT /api/configuration`
- `GET /api/health`
- `GET /api/health/{component}`

### MCP tools
- `/mcp/tools/inventory.list_locations`
- `/mcp/tools/inventory.check_location`
- `/mcp/tools/inventory.sync_location`
- `/mcp/tools/inventory.list_stale`
- `/mcp/tools/orders.find_by_order_number`
- `/mcp/tools/orders.find_by_fulfillment_order`
- `/mcp/tools/orders.get_lifecycle`

## Run locally
### Backend
```bash
./gradlew bootRun
```

### Frontend
```bash
cd frontend
npm install
npm run dev
```

## Build
```bash
./gradlew clean build
```

## Tests
```bash
./gradlew test
cd frontend && npm test
```

## Container image
- Jib: `./gradlew jibDockerBuild`
- Dockerfile: `docker build -t order-inventory-control-tower .`

## Config and secrets
- Use env vars from `.env.example`.
- Never commit production secrets.
