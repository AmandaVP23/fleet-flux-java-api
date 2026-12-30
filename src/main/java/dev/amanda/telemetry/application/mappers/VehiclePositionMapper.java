package dev.amanda.telemetry.application.mappers;

import dev.amanda.telemetry.domain.VehiclePosition;
import dev.amanda.telemetry.dto.VehiclePositionResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "jakarta")
public interface VehiclePositionMapper {
    VehiclePositionResponseDTO toDto(VehiclePosition vehiclePosition);
}
