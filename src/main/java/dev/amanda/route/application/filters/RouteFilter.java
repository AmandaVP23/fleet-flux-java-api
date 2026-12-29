package dev.amanda.route.application.filters;

import dev.amanda.route.domain.RouteStatus;

public record RouteFilter(Long organizationId, RouteStatus status) {
    public RouteFilter withOrganizationId(Long organizationId) {
        return new RouteFilter(organizationId, status);
    }
}
