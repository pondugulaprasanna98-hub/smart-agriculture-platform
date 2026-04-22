# AGENTS Guide

This file gives coding agents the minimum context needed to work safely and consistently in this repository.

## Project Context

- Repository purpose: cloud-native agriculture platform scaffold.
- Current state: documentation-first, implementation-light.
- Primary goal: preserve boundaries while incrementally adding code.

## Repository Map

- `apps/`: user-facing applications (web and mobile).
- `services/`: backend APIs and domain services.
- `platform/`: cross-cutting platform capabilities (events, data, analytics).
- `modules/`: business capability definitions and ownership boundaries.
- `infra/`: infrastructure and deployment guidance.
- `integrations/`: external contracts and system integration assets.
- `docs/`: architecture, standards, planning, and product docs.

## Working Rules

- Read relevant docs in `docs/` before implementing new features.
- Keep module boundaries clear; avoid cross-domain coupling without explicit interface definitions.
- Place backend runtime code in `services/` unless the change is clearly platform-level.
- Place reusable cross-domain components in `platform/`, not inside a single service.
- When adding code to a new area, add or update a local `README.md` explaining purpose and ownership.

## Coding and Change Conventions

- Prefer small, incremental changes over large refactors.
- Do not hardcode secrets, tokens, keys, or credentials.
- Keep configuration externalized (environment variables or config files).
- Add tests for new behavior when test infrastructure exists in that area.
- Update documentation for any architectural or contract-impacting change.

## Validation Checklist (Before Finishing)

- Build/test commands for touched area run successfully (if present).
- Lint/format checks pass for touched files (if configured).
- Any API/interface change is documented in the relevant module/service docs.
- No unrelated files are modified.

## Service Placement Guidance

- Use `services/` for deployable backend business services (for example, `services/farm-core-service`).
- Use `apps/` for UI apps and client delivery surfaces.
- Use `platform/` for shared infrastructure capabilities consumed by multiple services/apps.

## If Commands Are Missing

If a directory does not yet define build/test/lint commands:

- Add a short section in that directory's `README.md` with canonical local commands.
- Keep commands copy-paste ready and consistent with the chosen stack/tooling.
