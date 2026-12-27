package dev.amanda.route.application.use_cases;

import dev.amanda.infrastructure.shared.exception.ApiError;
import dev.amanda.infrastructure.shared.exception.BaseApiException;
import dev.amanda.route.domain.Route;
import dev.amanda.route.domain.RouteRepository;
import dev.amanda.vehicle_device_assignment.domain.VehicleDeviceAssignmentRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;

import java.time.Instant;

@Log
@ApplicationScoped
@RequiredArgsConstructor
public class StartRouteUseCase {

    private final RouteRepository routeRepository;
    private final VehicleDeviceAssignmentRepository vehicleDeviceAssignmentRepository;

    @Transactional
    public void execute(long routeId, long deviceId, Instant timestamp) {
        Route route = routeRepository.findByIdOrThrow(routeId);

        if (timestamp == null) {
            log.warning("Tried to start route without timestamp, routeId: " + routeId);
            return;
        }

        boolean assigned = vehicleDeviceAssignmentRepository
                .findActiveByVehicle(route.getVehicle().getId())
                .map(a -> a.getDevice().getId() == deviceId)
                .orElse(false);

        if (!assigned) {
            throw new BaseApiException(ApiError.DEVICE_NOT_ALLOWED_TO_START_ROUTE);
        }

        route.start(timestamp);

        routeRepository.persist(route);
    }
}
