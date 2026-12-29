package dev.amanda.telemetry.exceptions;

import dev.amanda.infrastructure.shared.exception.ApiError;
import dev.amanda.infrastructure.shared.exception.BaseApiException;

public class VehiclePositionNotFoundException extends BaseApiException {
    public VehiclePositionNotFoundException() {
        super(ApiError.VEHICLE_POSITION_NOT_FOUND);
    }
}
