package dev.amanda.telemetry.domain;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class VehiclePositionRepository implements PanacheRepositoryBase<VehiclePosition, VehiclePositionId> {

    // TODO: latest position per vehicle, positions of a route
    public Optional<VehiclePosition> findLatestByVehicle(long vehicleId) {
        return find("vehicleId = ?1 order by recordedAt desc", vehicleId)
                .firstResultOptional();
    }
}
