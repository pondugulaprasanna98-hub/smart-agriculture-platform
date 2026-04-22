# API Guidelines

## API Style
- Use REST for synchronous request-response APIs.
- Use event contracts for asynchronous workflows.

## Standards
- Define APIs in OpenAPI format.
- Version endpoints with clear deprecation windows.
- Return structured error payloads with machine-readable codes.

## Security
- Enforce authentication at the gateway.
- Apply role and policy checks in downstream services.
- Log all sensitive operations for auditability.

## Reliability
- Support idempotency for write operations.
- Define timeout and retry strategy per endpoint category.
- Publish rate-limit policies and quotas.
