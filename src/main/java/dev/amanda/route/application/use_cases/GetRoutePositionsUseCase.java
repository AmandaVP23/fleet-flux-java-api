package dev.amanda.route.application.use_cases;

import dev.amanda.infrastructure.oidc.AuthContext;
import dev.amanda.route.domain.Route;
import dev.amanda.route.domain.RouteRepository;
import dev.amanda.telemetry.application.mappers.VehiclePositionMapper;
import dev.amanda.telemetry.domain.VehiclePositionRepository;
import dev.amanda.telemetry.dto.VehiclePositionResponseDTO;
import dev.amanda.telemetry.exceptions.VehiclePositionNotFoundException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;

@ApplicationScoped
@RequiredArgsConstructor
public class GetRoutePositionsUseCase {

    private final RouteRepository routeRepository;
    private final VehiclePositionRepository vehiclePositionRepository;
    private final VehiclePositionMapper vehiclePositionMapper;

    @Transactional
    public List<VehiclePositionResponseDTO> execute(Long id, AuthContext authContext) {
        // TODO: list the route's positions and map them to DTOs
        Route route = authContext.isSuperAdmin()
                ? routeRepository.findByIdOrThrow(id)
                : routeRepository.findByIdAndOrgUnitOrThrow(id, authContext.getOrganizationId());

        return vehiclePositionRepository
                .listByRoute(id)
                .stream()
                .map(vehiclePositionMapper::toDto)
                .toList();
    }
}
