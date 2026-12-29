package dev.amanda.vehicle.applications.use_cases;

import dev.amanda.infrastructure.oidc.AuthContext;
import dev.amanda.telemetry.application.mappers.VehiclePositionMapper;
import dev.amanda.telemetry.domain.VehiclePositionRepository;
import dev.amanda.telemetry.dto.VehiclePositionResponseDTO;
import dev.amanda.telemetry.exceptions.VehiclePositionNotFoundException;
import dev.amanda.vehicle.domain.Vehicle;
import dev.amanda.vehicle.domain.VehicleRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@ApplicationScoped
@RequiredArgsConstructor
public class GetVehicleLatestPositionUseCase {

    private final VehicleRepository vehicleRepository;
    private final VehiclePositionRepository vehiclePositionRepository;
    private final VehiclePositionMapper vehiclePositionMapper;

    @Transactional
    public VehiclePositionResponseDTO execute(Long id, AuthContext authContext) {
        Vehicle vehicle = authContext.isSuperAdmin()
                ? vehicleRepository.findByIdOrThrow(id)
                : vehicleRepository.findByIdInOrganizationOrThrow(id, authContext.getOrganizationId());

        return vehiclePositionRepository.findLatestByVehicle(id)
                .map(vehiclePositionMapper::toDto)
                .orElseThrow(VehiclePositionNotFoundException::new);
    }
}
