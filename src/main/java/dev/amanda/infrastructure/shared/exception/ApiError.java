package dev.amanda.infrastructure.shared.exception;

import lombok.Getter;

@Getter
public enum ApiError {
    INTERNAL_SERVER_ERROR(0, "Internal server error", 500),
    VALIDATION_ERROR(1, "Validation error: %s", 400),
    GENERIC_BAD_REQUEST(2, "%s", 400),
    NOT_ALLOWED(3, "Not allowed", 403),
    UNAUTHORIZED(4, "%s", 401),
    RESOURCE_NOT_FOUND(5, "%s", 404),
    METHOD_NOT_ALLOWED(6, "%s", 405),
    UNSUPPORTED_MEDIA_TYPE(7, "%s", 415),
    ORGANIZATION_WITH_SAME_NAME_ALREADY_EXISTS(100, "Organization with same name already exists", 409),
    ORGANIZATION_WITH_SAME_GENERATED_REALM_ALREADY_EXISTS(101, "Organization with same generated realm already exists", 409),
    ORGANIZATION_WITH_SAME_HOSTNAME_ALREADY_EXISTS(102, "Organization with same slug already exists", 409),
    REALM_KEYCLOAK_CONFLICT(103, "Keycloak conflict creating realm: %s", 409),
    USER_WITH_EMAIL_ALREADY_EXISTS(104, "User with same email already exists", 409),
    ORGANIZATION_NOT_FOUND(105, "Organization not found", 404),
    ORGANIZATION_INACTIVE(106, "Organization is deleted", 422),
    ORGANIZATION_NOT_INACTIVE(107, "Organization is not deleted", 422),
    USER_NOT_FOUND(108, "User not found", 404),
    VEHICLE_BRAND_NOT_FOUND(109, "Vehicle brand not found", 404),
    VEHICLE_BRAND_DELETED(110, "Vehicle brand is already deleted", 422),
    VEHICLE_BRAND_IS_USED(111, "Vehicle brand is being used", 400),
    VEHICLE_NOT_FOUND(112, "Vehicle not found", 404),
    USER_IS_NOT_DRIVER(113, "User is not driver", 400),
    VEHICLE_DRIVER_ASSIGNMENT_VEHICLE_CONFLICT(114, "Vehicle has assignment time conflict", 409),
    VEHICLE_DRIVER_ASSIGNMENT_DRIVER_CONFLICT(115, "Driver has assignment time conflict", 409),
    TRACKING_DEVICE_IMEI_CONFLICT(116, "Already exists a tracking device with given imei", 409),
    TRACKING_DEVICE_NOT_FOUND(117, "Tracking device not found", 404),
    TRACKING_DEVICE_ACTIVE_ASSIGNMENT_CONFLICT(118, "Tracking device is currently assigned to a vehicle", 409),
    VEHICLE_ASSIGNED_TO_TRACKING_DEVICE_CONFLICT(119, "Vehicle is currently assigned to a device", 409),
    TRACKING_DEVICE_VEHICLE_ACTIVE_ASSIGNMENT_ALREADY_EXISTS(120, "This vehicle and this tracking device are already assigned to each other", 409),
    VEHICLE_DRIVER_ASSIGNMENT_NOT_FOUND(121, "Vehicle to driver assignment not found", 404),
    ROUTE_SCHEDULED_DATE_MUST_BE_FUTURE(122, "The scheduled date must be in the future", 400),
    ORIGIN_MUST_BE_DIFFERENT_THAN_DESTINATION(123, "The origin must be different than destination", 409),
    ROUTE_NOT_FOUND(124, "No route found between the given coordinates", 404),
    ROUTING_SERVICE_UNAVAILABLE(125, "Routing service is currently unavailable", 503),
    ROUTE_ALREADY_CANCELLED(126, "Route is cancelled", 422),
    ROUTE_ALREADY_COMPLETED(127, "Route is already completed", 422),
    ROUTE_NOT_IN_PROGRESS(128, "Route is not in progress", 422),
    ROUTE_DETAILS_NOT_FOUND(129, "Route details not found", 404),
    DEVICE_NOT_ALLOWED_TO_START_ROUTE(130, "Device not allowed to start route", 409),
    DEVICE_NOT_ALLOWED_TO_COMPLETE_ROUTE(131, "Device not allowed to complete route", 409),
    VEHICLE_POSITION_NOT_FOUND(132, "Vehicle has no position yet", 404),
    STORED_FILE_NOT_FOUND(133, "File not found", 404),
    ORGANIZATION_ID_REQUIRED_FOR_VEHICLE_PHOTO(134, "organizationId is required to upload a vehicle photo", 400),;

    private final int errorCode;
    private final String message;
    private final int status;

    ApiError(int errorCode, String message, int status) {
        this.errorCode = errorCode;
        this.message = message;
        this.status = status;
    }

    /**
     * Maps an HTTP status coming from a JAX-RS WebApplicationException to the matching error code,
     * falling back to GENERIC_BAD_REQUEST for statuses without a dedicated code.
     */
    public static ApiError fromHttpStatus(int status) {
        return switch (status) {
            case 401 -> UNAUTHORIZED;
            case 403 -> NOT_ALLOWED;
            case 404 -> RESOURCE_NOT_FOUND;
            case 405 -> METHOD_NOT_ALLOWED;
            case 415 -> UNSUPPORTED_MEDIA_TYPE;
            default -> GENERIC_BAD_REQUEST;
        };
    }

    public String format(Object... args) {
        return String.format(message, args);
    }
}

