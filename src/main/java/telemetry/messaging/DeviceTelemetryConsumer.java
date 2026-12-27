package telemetry.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.smallrye.common.annotation.Blocking;
import io.smallrye.reactive.messaging.mqtt.MqttMessage;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.java.Log;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import telemetry.dto.DeviceTelemetryMessage;

import java.util.concurrent.CompletionStage;

@Log
@ApplicationScoped
public class DeviceTelemetryConsumer {

    @Inject
    ObjectMapper objectMapper;

    @Incoming("device-telemetry")
    @Blocking
    public CompletionStage<Void> consume(MqttMessage<byte[]> message) {
        try {
            DeviceTelemetryMessage telemetryMessage = objectMapper.readValue(message.getPayload(), DeviceTelemetryMessage.class);
            log.warning("Received device event on " + message.getTopic() + ": " + message.getPayload());
        } catch (Exception e) {
            log.warning("Rejected device telemetry on " + message.getTopic());
            log.warning(e.getMessage());
        }

        return message.ack();
    }
}
