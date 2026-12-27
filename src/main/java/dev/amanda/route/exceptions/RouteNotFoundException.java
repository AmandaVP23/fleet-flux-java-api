package dev.amanda.route.exceptions;

import dev.amanda.infrastructure.shared.exception.ApiError;
import dev.amanda.infrastructure.shared.exception.BaseApiException;

public class RouteNotFoundException extends BaseApiException {
    public RouteNotFoundException() {
        super(ApiError.ROUTE_NOT_FOUND);
    }
}
