# Non-Functional Requirements and Constraints

## NFR-01 Security

- All device-cloud communication must use mutual TLS with per-device certificates.
- Topic and resource access must be tenant-isolated via policy variables and tags.
- At-rest encryption must be enabled for storage services (S3, Timestream, DynamoDB).
- Upload authorization must use short-lived presigned URLs; no long-lived cloud credentials on devices.
- Platform must maintain auditable logs for access, policy actions, and data movement.

## NFR-02 Performance and Latency

- Drone telemetry should support near real-time 1 Hz publish intervals.
- Weed robot active mode telemetry should support 5-second cadence.
- Edge-local inference and response is required for low-latency operations.
- Safety-critical automation (recall/stop) should be near-immediate after threshold events.

## NFR-03 Reliability and Continuity

- Platform must handle intermittent field connectivity without data loss.
- Edge buffering must preserve timestamp order for replay after reconnect.
- Retained command delivery and shadow sync must tolerate temporary device disconnects.

## NFR-04 Scalability

- Single regional endpoint must support multi-tenant operation.
- Stream and storage design must support heterogeneous device cadences and payload classes.
- Routing and processing layers must scale with increased tenant, district, and device counts.

## NFR-05 Data Governance

- Time-series schema must preserve tenant, district, farm, and zone dimensions for governance.
- Retention windows must vary by domain and artifact class (operational, audit, imagery, processed outputs).
- Cross-tenant data joins and unscoped reads must be prevented by design.

## NFR-06 Maintainability and Operability

- Device profiles, topic contracts, and command contracts must remain versioned and explicit.
- Alerting and diagnostics must be available for both cloud and edge operations.
- OTA mechanisms must support device-specific upgrade paths and verification fields (version, checksum).

## Technical Constraints

- MQTT payload size limits require media transfer through HTTPS upload path.
- Flat JSON key structure is required for current rule and time-series ingestion model.
- Deployment region baseline is AWS ap-south-1 (Mumbai).
- Edge dependencies include Greengrass v2 for gateway-connected device classes.

## Compliance and Program Constraints

- Documentation is marked confidential and appears intended for restricted/government bid usage.
- Regional language advisory delivery is expected for farmer communication workflows.
