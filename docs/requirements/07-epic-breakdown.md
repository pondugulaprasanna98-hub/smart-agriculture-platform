# Epic Breakdown (Sprint-Ready)

## EPIC-01 Requirements and Contract Finalization

- Finalize unresolved requirement questions.
- Publish versioned contract docs (topic, telemetry, commands, shadow).
- Define MVP acceptance criteria.

## EPIC-02 Core Service Foundation

- Set up/extend service modules for registry, ingest, command, advisory, upload.
- Add tenant context propagation and configuration strategy.
- Add baseline observability hooks (structured logs, correlation ID).

## EPIC-03 Telemetry Ingestion and Validation

- Implement D2C ingestion for MVP device types.
- Add schema validation and normalization.
- Add derived metric computation and routing.

## EPIC-04 Command and Shadow Control

- Implement C2D command dispatch with contract-level validation.
- Implement shadow desired/reported handlers.
- Implement command execution status feedback.

## EPIC-05 Alerts and Advisory Automation

- Implement threshold rules for battery, wind, and soil moisture.
- Implement advisory output pipeline (internal event + notification adapter).
- Add tenant/district scoped routing for notifications.

## EPIC-06 Upload Authorization and Media Pipeline

- Implement upload-request event handling.
- Implement presigned URL generation with tenant key-prefix enforcement.
- Implement object-created trigger handoff to prediction orchestration.

## EPIC-07 Security and Isolation

- Enforce tenant isolation in message routing, storage writes, and query filters.
- Add test cases for forbidden cross-tenant publish/subscribe and data access.
- Add audit trail coverage for sensitive actions.

## EPIC-08 Testing and Release Readiness

- Unit tests for DTO validators and rule evaluators.
- Integration tests for D2C/C2D and advisory paths.
- Documentation and runbook completion.

## Suggested Initial Story Sequence

1. EPIC-01 -> EPIC-02
2. EPIC-03 + EPIC-04 (parallel where possible)
3. EPIC-05
4. EPIC-06
5. EPIC-07
6. EPIC-08

## MVP Story Map (First Increment)

- Ingest telemetry from Spray Drone, Weather Station, Soil Sensor.
- Trigger and dispatch critical alert workflows.
- Execute and verify mission/recall + shadow config commands.
- Store telemetry and expose advisory-ready outputs.
