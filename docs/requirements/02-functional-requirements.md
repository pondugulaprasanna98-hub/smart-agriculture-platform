# Functional Requirements

## FR-01 Multi-Tenant Device Identity and Isolation

- **FR-01.1** Device identities shall follow a structured naming schema containing tenant, device type, district, zone, and serial.
- **FR-01.2** Every thing/certificate/policy shall be tagged with tenant and operational metadata (district, farm, zone, device type, env).
- **FR-01.3** MQTT topics shall be tenant-scoped (`agri/{tenant}/{district}/{device_type}/{thing}/...`).
- **FR-01.4** IoT policies shall restrict publish/subscribe/connect access using principal tags and thing context.
- **FR-01.5** Fleet provisioning shall validate serial and tenant association before certificate issuance.

## FR-02 Device Profiles and Connectivity

- **FR-02.1** Platform shall support profiles for spray drone, multispectral drone, survey drone, weed robot, weather station, and soil sensor.
- **FR-02.2** Connectivity paths shall include direct cellular MQTT, LoRaWAN/NB-IoT via Greengrass gateway, and HTTPS for large payload transfer.
- **FR-02.3** Each profile shall define keep-alive/session/QoS behavior and named shadow usage.

## FR-03 Telemetry Ingestion (D2C)

- **FR-03.1** Devices shall publish flat JSON telemetry payloads (top-level keys only).
- **FR-03.2** Drone telemetry shall publish at 1 Hz with variant-specific additional keys.
- **FR-03.3** Weed robot telemetry shall publish at 5 s in active modes and 30 s in idle.
- **FR-03.4** Weather telemetry shall publish every 15 minutes via gateway.
- **FR-03.5** Soil telemetry shall publish every 30 minutes via gateway.

## FR-04 Device Control and Configuration (C2D)

- **FR-04.1** Commands shall be delivered by MQTT QoS 1; retained where stateful replay is needed.
- **FR-04.2** Configuration updates shall use shadow desired/reported synchronization.
- **FR-04.3** Diagnostics and info retrieval shall support RPC request/response workflows.
- **FR-04.4** OTA updates shall use IoT Jobs and profile-specific delivery pathways.

## FR-05 Media and File Upload

- **FR-05.1** Device shall request upload authorization through MQTT `events/upload-request`.
- **FR-05.2** Backend shall issue tenant-scoped, time-limited presigned S3 URLs after validation.
- **FR-05.3** Device shall upload directly to S3 via HTTPS PUT/POST using the provided URL.
- **FR-05.4** S3 object creation shall trigger prediction/state-machine workflows by file type.
- **FR-05.5** Multispectral video shall support selective zone-based recording instead of continuous recording.

## FR-06 AI Prediction and Advisory

- **FR-06.1** Multispectral uploads shall trigger NDVI/NDWI processing and crop health classification.
- **FR-06.2** Damage and yield predictions shall combine imagery and contextual agronomic signals.
- **FR-06.3** Weed frames shall trigger species identification, density updates, and optional auto-removal command generation.
- **FR-06.4** Soil and weather feeds shall drive irrigation and flight safety advisories.
- **FR-06.5** Prediction outputs shall be written to device/server attributes and surfaced to user channels (app/SMS/alerts).

## FR-07 Edge Processing

- **FR-07.1** Greengrass components shall bridge LoRaWAN/NB-IoT payloads to IoT Core.
- **FR-07.2** Edge services shall support local inference and local rule evaluation for latency-critical actions.
- **FR-07.3** Stream Manager shall buffer telemetry during WAN outages and replay in order after reconnect.
- **FR-07.4** Edge OTA coordination shall support local delivery to constrained sensor/robot endpoints.

## FR-08 Event Routing and Analytics

- **FR-08.1** IoT Rules Engine shall route telemetry/events to Kinesis, Lambda, SNS, and republish actions.
- **FR-08.2** Rules shall include threshold-based safety and operational triggers (battery, obstacle, moisture, wind).
- **FR-08.3** Kinesis streams shall separate device domains and partition by tenant identifier.
- **FR-08.4** Lambda processors shall enrich, compute derived metrics, persist, and trigger downstream advisory flows.

## FR-09 Time-Series and Retention

- **FR-09.1** Timestream tables shall persist telemetry by device domain with tenant/farm/zone dimensions.
- **FR-09.2** Retention policies shall separate short hot storage and long cold storage by table class.
- **FR-09.3** S3 lifecycle policies shall vary by artifact type (raw imagery, processed outputs, logs, mission files, models).

## FR-10 Security and Access Control

- **FR-10.1** Mutual TLS with unique X.509 certificates shall be required for device connections.
- **FR-10.2** Certificate principal tags shall carry tenant identity for policy-based topic/resource isolation.
- **FR-10.3** Presigned URL issuance shall validate device tenant and requested target path.
- **FR-10.4** API access shall enforce tenant-aware authorization (claims + ABAC controls).
- **FR-10.5** Security audit, anomaly detection, and operation logs shall be tenant-attributed.
