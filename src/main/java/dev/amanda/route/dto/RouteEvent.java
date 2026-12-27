package dev.amanda.route.dto;

import java.time.Instant;

public record RouteEvent(
        RouteEventType eventType,
        Long routeId,
        Instant timestamp
) {}
