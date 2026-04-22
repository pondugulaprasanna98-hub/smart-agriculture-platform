# Client Requirements (Extracted)

## Product Context

- **Platform**: AWS IoT Core based smart agriculture monitoring platform for West Maharashtra.
- **Primary device families**: spray drones, multispectral drones, survey drones, weed removal robots, weather stations, soil sensors.
- **Deployment model**: multi-tenant platform shared by state departments, district agencies, and private operators.
- **Document baseline**: `AWS_IoT_SmartAgriculture_TSD_v3.docx` (Version 2.0, April 2026).

## Business Outcomes

- Provide a single regional IoT platform with strict tenant and district isolation.
- Enable real-time field telemetry, remote command execution, and autonomous edge/cloud decisioning.
- Support imagery/video pipelines for crop health, damage detection, yield prediction, and weed identification.
- Improve operational efficiency with selective recording, edge inferencing, and automated alerts/advisories.

## In-Scope Capabilities

1. **Multi-tenant IoT foundation**
   - Tenant-aware thing naming, tags, policies, topic namespace, and fleet provisioning.
2. **Device telemetry (D2C)**
   - Standardized flat JSON telemetry across all supported device variants.
3. **Command and control (C2D)**
   - MQTT commands, shadow-based configuration, RPC diagnostics, and OTA via IoT Jobs.
4. **Media ingestion pipeline**
   - Presigned URL based HTTPS upload for images, videos, mission files, and device logs.
5. **AI prediction workflows**
   - NDVI/NDWI, crop health, damage estimation, yield prediction, weed detection, and irrigation advisories.
6. **Edge processing**
   - Greengrass-based local inference, protocol bridging, buffering, and local alarms.
7. **Analytics and storage**
   - Kinesis buffering, Lambda processing, and Timestream time-series persistence.
8. **Security and compliance controls**
   - Per-device certificates, tenant-scoped policies, encrypted data paths, and audit traceability.

## Stakeholders and Actor Groups

- State agriculture department users.
- District operations teams.
- Private farm operators.
- Field technicians/operators.
- Farmers receiving advisories.
- Platform administrators and security/compliance teams.

## High-Level Requirement Statements

- The system shall support a **single AWS IoT Core endpoint** serving multiple tenants without cross-tenant data leakage.
- The system shall provide **bidirectional communication** for all onboarded device families.
- The system shall support **large media transfer outside MQTT**, using secure temporary upload URLs.
- The system shall deliver **predictive insights** derived from telemetry and media payloads.
- The system shall sustain **degraded network environments** through edge buffering and local decisioning.
- The system shall enforce **tenant-aware access control, routing, storage, and audit logging** end-to-end.
