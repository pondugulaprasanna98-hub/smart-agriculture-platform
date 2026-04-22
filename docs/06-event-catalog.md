# Event Catalog (Starter)

## Naming Convention
`<domain>.<entity>.<action>.v<version>`

## Sample Events
- `farm.plot.created.v1`
- `farm.task.assigned.v1`
- `intelligence.alert.raised.v1`
- `iot.sensor.reading.ingested.v1`
- `commerce.transaction.completed.v1`

## Event Contract Requirements
- Event name and version
- Producer service
- Consumer services
- Payload schema and optional fields
- Delivery guarantees and retry behavior
