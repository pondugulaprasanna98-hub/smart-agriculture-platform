# Use Cases

## UC-01 Onboard New Device (Fleet Provisioning)

- **Primary actor**: Device provisioning service / field engineer.
- **Preconditions**: Device firmware contains bootstrap identity and tenant metadata.
- **Trigger**: Device first connects to platform.
- **Main flow**:
  1. Device initiates provisioning request.
  2. Pre-provisioning validation checks serial against tenant registry.
  3. Platform creates thing, certificate, policy bindings, and tags.
  4. Device receives operational certificate and begins normal telemetry.
- **Postconditions**: Device is tenant-isolated and production-registered.

## UC-02 Publish Operational Telemetry

- **Primary actor**: Any onboarded field device.
- **Preconditions**: Device connected and authenticated.
- **Trigger**: Scheduled interval or mission state transition.
- **Main flow**:
  1. Device publishes flat telemetry JSON to tenant-scoped topic.
  2. IoT Rule routes message to stream and/or alert paths.
  3. Stream/Lambda pipelines enrich and store data.
  4. Dashboards and operations users consume latest state.
- **Postconditions**: Time-series and operational events are persisted and actionable.

## UC-03 Execute Remote Device Command

- **Primary actor**: Operations user / automation service.
- **Preconditions**: Target device online or reconnect-capable.
- **Trigger**: User action (e.g., recall), or automation alert.
- **Main flow**:
  1. Cloud publishes command topic or shadow desired update.
  2. Device receives command (or on reconnect if retained).
  3. Device executes action and publishes updated telemetry/report.
  4. Platform confirms command result from reported state.
- **Postconditions**: Device behavior is changed according to policy/command contract.

## UC-04 Upload Media for Analysis

- **Primary actor**: Multispectral drone / survey drone / weed robot.
- **Preconditions**: Capture data available on device.
- **Trigger**: Mission event, waypoint cadence, or weed-detection event.
- **Main flow**:
  1. Device sends upload-request event with metadata.
  2. Backend validates tenant/scope and returns presigned URL.
  3. Device uploads file directly to S3.
  4. S3 event starts prediction pipeline.
- **Postconditions**: Media artifact stored and queued for processing.

## UC-05 Run AI Prediction Pipeline

- **Primary actor**: Step Functions orchestration.
- **Preconditions**: S3 object created for supported file type.
- **Trigger**: EventBridge rule on object creation.
- **Main flow**:
  1. Pipeline routes task based on file type.
  2. ML/Lambda tasks compute domain output (e.g., NDVI, weed species, yield estimate).
  3. Results are written to IoT/server attributes and persisted stores.
  4. Notifications/advisories are sent to stakeholders.
- **Postconditions**: Decision-support insights are available to users and automation.

## UC-06 Automatic Safety Recall on Threshold Breach

- **Primary actor**: Rules Engine / Lambda safety automation.
- **Preconditions**: Active mission telemetry stream.
- **Trigger**: Critical threshold (low battery, obstacle, extreme weather).
- **Main flow**:
  1. Rule condition matches incoming telemetry.
  2. System emits critical alert to operations.
  3. System publishes retained recall/stop command.
  4. Device transitions to safe mode and reports status.
- **Postconditions**: Safety risk is mitigated with auditable automation.

## UC-07 Edge-Mode Continuity During WAN Outage

- **Primary actor**: Greengrass gateway.
- **Preconditions**: District edge gateway online.
- **Trigger**: Cloud WAN link interruption.
- **Main flow**:
  1. Edge components continue local ingest and evaluation.
  2. Stream Manager buffers telemetry/events on local disk.
  3. Latency-critical local actions continue (alarms, local control logic).
  4. On reconnect, buffered messages replay in timestamp order.
- **Postconditions**: No critical operational blind spot during temporary disconnection.

## UC-08 Tenant-Scoped Data Access in APIs and Analytics

- **Primary actor**: Authenticated user/client application.
- **Preconditions**: Valid token with tenant claims.
- **Trigger**: User requests dashboard/API data.
- **Main flow**:
  1. API authorizer validates identity and tenant role claims.
  2. Query/read access is scoped to tenant resources.
  3. Cross-tenant access attempts are rejected and logged.
- **Postconditions**: Data privacy boundaries remain intact across shared infrastructure.
