package telemetry.dto;

import java.time.Instant;

public record DeviceTelemetryMessage(
        Long vehicleId,
        Instant timestamp,
        double lat,
        double lon,
        double speed
) {}
