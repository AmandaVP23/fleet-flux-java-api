package dev.amanda.telemetry.domain;

import java.io.Serializable;
import java.time.Instant;

public record VehiclePositionId(Long vehicleId, Instant recordedAt) implements Serializable {}
