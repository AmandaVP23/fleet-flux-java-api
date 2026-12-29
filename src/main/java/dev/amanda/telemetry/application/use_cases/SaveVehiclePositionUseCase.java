package dev.amanda.telemetry.application.use_cases;

import dev.amanda.route.domain.RouteRepository;
import dev.amanda.telemetry.domain.VehiclePosition;
import dev.amanda.telemetry.domain.VehiclePositionId;
import dev.amanda.telemetry.domain.VehiclePositionRepository;
import dev.amanda.vehicle_device_assignment.domain.VehicleDeviceAssignment;
import dev.amanda.vehicle_device_assignment.domain.VehicleDeviceAssignmentRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import dev.amanda.telemetry.dto.DeviceTelemetryMessage;

import java.util.Optional;

@Log
@ApplicationScoped
@RequiredArgsConstructor
public class SaveVehiclePositionUseCase {

    private final VehicleDeviceAssignmentRepository vehicleDeviceAssignmentRepository;
    private final VehiclePositionRepository vehiclePositionRepository;
    private final RouteRepository routeRepository;

    @Transactional
    public void execute(long deviceId, DeviceTelemetryMessage message) {
        if (message.routeId() == null) {
            log.warning("Telemetry without routeId from device " + deviceId);
            return;
        }

        Optional<VehicleDeviceAssignment> assignment = vehicleDeviceAssignmentRepository.findActiveByDevice(deviceId);

        if (assignment.isEmpty()) {
            log.warning("Telemetry from unassigned device " + deviceId);
            return;
        }

        Long vehicleId = assignment.get().getVehicle().getId();

        if (!vehicleId.equals(message.vehicleId())) {
            log.warning("Vehicle mismatch from device " + deviceId
                    + ": message says " + message.vehicleId()
                    + ", assignment says " + vehicleId);
        }

        boolean validRoute = routeRepository.findByIdOptional(message.routeId())
                .map(route -> route.getVehicle().getId().equals(vehicleId))
                .orElse(false);

        if (!validRoute) {
            log.warning("Invalid routeId " + message.routeId() + " from device " + deviceId);
            return;
        }

        var positionId = new VehiclePositionId(vehicleId, message.timestamp());

        if (vehiclePositionRepository.findByIdOptional(positionId).isPresent()) {
            return;
        }

        VehiclePosition vehiclePosition = new VehiclePosition();
        vehiclePosition.setVehicleId(vehicleId);
        vehiclePosition.setLon(message.lon());
        vehiclePosition.setLat(message.lat());
        vehiclePosition.setRouteId(message.routeId());
        vehiclePosition.setSpeed(message.speed());
        vehiclePosition.setRecordedAt(message.timestamp());

        vehiclePositionRepository.persist(vehiclePosition);
    }
}
