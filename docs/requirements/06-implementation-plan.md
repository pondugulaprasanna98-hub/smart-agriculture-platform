# Implementation Plan

## Objective

Implement the smart agriculture platform incrementally from a documentation-first baseline, with strict multi-tenant isolation and a practical MVP-first rollout.

## Delivery Principles

- Build in small, testable increments.
- Keep service/module boundaries clear (`services/` for runtime, `platform/` for shared capabilities).
- Finalize contracts before heavy implementation.
- Prioritize safety-critical and operationally critical flows first.

## Phase Plan

## Phase 1: Scope Freeze and Contract Baseline

- Validate extracted requirements with business and technical stakeholders.
- Close critical items in `05-open-questions.md`.
- Freeze version `v1` contracts for:
  - MQTT topic patterns
  - D2C telemetry payloads
  - C2D command payloads
  - Shadow state shapes
  - upload-request event schema
- Define MVP device scope and acceptance criteria.

## Phase 2: Service Foundation

- Set up/extend `services/farm-core-service` with clear modules:
  - Device Registry
  - Telemetry Ingest
  - Command Dispatcher
  - Alerting/Advisory
  - Upload URL Orchestrator
- Add environment-driven configuration and tenant context middleware.
- Add README command section if missing (run/test/lint/build).

## Phase 3: IoT Core Runtime Flows

- Implement D2C ingestion handlers for selected MVP device types.
- Implement C2D command dispatch with QoS/retain semantics as required by contract.
- Implement shadow desired/reported sync handlers.
- Add command acknowledgment and status tracking.

## Phase 4: Data and Processing Pipeline

- Implement event normalization and schema validation.
- Implement derived metric processors (battery ETA, spray ETA, moisture advisory trigger).
- Persist telemetry through storage abstraction aligned with Timestream table design.
- Add stream/event replay-safe logic for intermittent connectivity scenarios.

## Phase 5: Upload and Prediction Orchestration

- Implement `upload-request` handling and presigned URL issuance.
- Enforce tenant prefix validation on requested object keys.
- Add object-created trigger integration to prediction orchestration pipeline.
- Persist prediction outputs to server/device attributes and advisory channels.

## Phase 6: Edge and Automation Alignment

- Define cloud/edge contracts for Greengrass-connected flows.
- Implement latency-critical automation hooks (recall/stop).
- Ensure local-first fallback behavior is compatible with cloud replay.

## Phase 7: Security Hardening and Compliance

- Enforce tenant-scoped authorization checks in all handlers and queries.
- Add audit logging with request correlation IDs.
- Add negative tests for cross-tenant access attempts.
- Validate encryption and sensitive flow assumptions in docs.

## Phase 8: Verification and Release Readiness

- Unit tests for validators, mappers, and decision rules.
- Integration tests for telemetry, commands, upload, and advisory flows.
- Contract tests for MQTT payload compatibility.
- Documentation updates for architecture, contracts, and runbooks.

## MVP Recommendation (First Delivery Slice)

- Device scope: Spray Drone, Weather Station, Soil Sensor.
- Included capabilities:
  - Core D2C ingestion
  - Critical alert triggers (battery, wind, moisture)
  - Core C2D commands (`cmd/mission`, `cmd/recall`, shadow config)
  - Basic advisories
- Deferred capabilities:
  - Full multispectral heavy media pipeline
  - Full weed robot auto-removal orchestration

## Risks and Mitigation

- **Contract drift**: prevent with versioned schema docs and contract tests.
- **Cross-tenant leakage**: prevent with tenant-aware guards and negative test suite.
- **Field connectivity instability**: mitigate with idempotent consumers and replay-safe processing.
- **Complexity overload**: control with MVP-first phased delivery.

## Exit Criteria for MVP

- End-to-end D2C/C2D flow proven for all MVP device types.
- Threshold alerts generated and observed in test environment.
- Tenant isolation checks pass in integration and negative tests.
- Documentation and run commands are complete for handoff.
