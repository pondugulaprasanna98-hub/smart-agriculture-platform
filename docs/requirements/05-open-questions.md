# Open Questions and Assumptions

## Open Questions for Client Clarification

- What are the exact SLA/SLO targets (ingestion latency, command latency, uptime) per device type?
- What tenant onboarding workflow is expected for non-government/private partners?
- Which commands require operator approval vs full automation (especially auto-removal and recalls)?
- What are the acceptable false-positive/false-negative thresholds for AI outputs?
- What are the legal/compliance requirements for media retention, especially drone video?
- How should conflicts be resolved when edge and cloud decisions disagree?
- What is the expected offline duration tolerance per district before manual intervention?
- What external systems are mandatory for integration in phase 1 (ERP, GIS, subsidy systems)?
- What role matrix is required for API/dashboard users (district officer, operator, supervisor, farmer)?
- What is the expected localization scope beyond Marathi (languages/channels)?

## Working Assumptions Used in This Extraction

- The provided technical solution document is the authoritative baseline for requirements.
- Existing topic contracts and naming patterns are stable for initial implementation.
- Multi-tenant isolation is a hard, non-negotiable requirement across all layers.
- Device-specific telemetry and command contracts are treated as canonical.
- Edge processing is mandatory for gateway-connected and latency-critical use cases.

## Recommended Next Documentation Artifacts

- `docs/requirements/06-epic-breakdown.md` (epics and story mapping by module).
- `docs/requirements/07-api-and-event-contracts.md` (JSON schema and topic contract versioning).
- `docs/requirements/08-acceptance-criteria.md` (testable acceptance criteria per FR/UC).
