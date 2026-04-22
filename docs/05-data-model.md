# Data Model Overview

## Core Entities
- Farmer
- Farm
- Plot
- Crop Cycle
- Task
- Observation
- Alert
- Advisory
- Transaction

## Data Ownership
- Each domain service owns its write model.
- Shared reporting views are generated via event pipelines.

## Storage Patterns
- Use PostgreSQL for transactional consistency.
- Use NoSQL for high-scale key-value and document workloads.
- Use object storage for large files and raw telemetry.
- Use search indexes for query-heavy analytics and dashboards.
