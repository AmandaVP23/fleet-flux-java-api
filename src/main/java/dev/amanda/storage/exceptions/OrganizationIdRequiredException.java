package dev.amanda.storage.exceptions;

import dev.amanda.infrastructure.shared.exception.ApiError;
import dev.amanda.infrastructure.shared.exception.BaseApiException;

public class OrganizationIdRequiredException extends BaseApiException {
    public OrganizationIdRequiredException() {
        super(ApiError.ORGANIZATION_ID_REQUIRED_FOR_VEHICLE_PHOTO);
    }
}
