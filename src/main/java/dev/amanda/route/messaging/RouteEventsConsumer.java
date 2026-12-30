package dev.amanda.route.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.amanda.route.application.use_cases.CompleteRouteUseCase;
import dev.amanda.route.application.use_cases.StartRouteUseCase;
import dev.amanda.route.dto.RouteEvent;
import dev.amanda.route.dto.RouteEventType;
import io.smallrye.common.annotation.Blocking;
import io.smallrye.reactive.messaging.mqtt.MqttMessage;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.java.Log;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.util.concurrent.CompletionStage;

@Log
@ApplicationScoped
public class RouteEventsConsumer {
    @Inject
    ObjectMapper objectMapper;

    @Inject
    StartRouteUseCase startRouteUseCase;

    @Inject
    CompleteRouteUseCase completeRouteUseCase;

    @Incoming("device-events")
    @Blocking
    public CompletionStage<Void> consume(MqttMessage<byte[]> message) {
        try {
            // fleet/devices/{deviceId}/events
            long deviceId = Long.parseLong(message.getTopic().split("/")[2]);
            RouteEvent event = objectMapper.readValue(message.getPayload(), RouteEvent.class);

            switch (event.eventType()) {
                case ROUTE_STARTED -> startRouteUseCase.execute(event.routeId(), deviceId, event.timestamp());
                case ROUTE_COMPLETED -> completeRouteUseCase.execute(event.routeId(), deviceId, event.timestamp());
                default -> { } // ignore other event types
            }
        } catch (Exception e) {
            log.warning("Rejected device event on " + message.getTopic());
            log.warning(e.getMessage());
        }

        return message.ack();
    }
}
