package dev.amanda.telemetry.domain;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class VehiclePositionRepository implements PanacheRepositoryBase<VehiclePosition, VehiclePositionId> {

    public Optional<VehiclePosition> findLatestByVehicle(long vehicleId) {
        return find("vehicleId = ?1 order by recordedAt desc", vehicleId)
                .firstResultOptional();
    }

    public List<VehiclePosition> listByRoute(long routeId) {
        return find("routeId = ?1 order by recordedAt asc", routeId).stream().toList();
    }
}
