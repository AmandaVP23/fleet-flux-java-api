package dev.amanda.telemetry.domain;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VehiclePositionRepository implements PanacheRepositoryBase<VehiclePosition, VehiclePositionId> {

    // TODO: latest position per vehicle, positions of a route
}
