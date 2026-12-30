package dev.amanda.telemetry.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
public class VehiclePositionResponseDTO {
    private Long vehicleId;
    private Long routeId;
    private Instant recordedAt;
    private double lat;
    private double lon;
    private double speed; // metres per second
}
