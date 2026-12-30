package dev.amanda.telemetry.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "vehicle_position")
@IdClass(VehiclePositionId.class)
@Getter
@Setter
public class VehiclePosition {

    @Id
    private Long vehicleId;

    @Id
    private java.time.Instant recordedAt;

    private Long routeId;

    private double lat;

    private double lon;

    private double speed;
}
