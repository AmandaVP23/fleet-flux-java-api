package dev.amanda.telemetry.dto;

import java.time.Instant;

public record DeviceTelemetryMessage(
        Long vehicleId,
        Instant timestamp,
        Long routeId,
        double lat,
        double lon,
        double speed
) {}
