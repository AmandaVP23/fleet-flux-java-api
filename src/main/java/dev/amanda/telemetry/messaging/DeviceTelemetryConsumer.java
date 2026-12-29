package dev.amanda.telemetry.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.amanda.telemetry.application.use_cases.SaveVehiclePositionUseCase;
import io.smallrye.common.annotation.Blocking;
import io.smallrye.reactive.messaging.mqtt.MqttMessage;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.java.Log;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import dev.amanda.telemetry.dto.DeviceTelemetryMessage;

import java.util.concurrent.CompletionStage;

@Log
@ApplicationScoped
public class DeviceTelemetryConsumer {

    @Inject
    ObjectMapper objectMapper;

    @Inject
    SaveVehiclePositionUseCase saveVehiclePositionUseCase;

    @Incoming("device-telemetry")
    @Blocking
    public CompletionStage<Void> consume(MqttMessage<byte[]> message) {
        try {
            long deviceId = Long.parseLong(message.getTopic().split("/")[2]);
            DeviceTelemetryMessage telemetryMessage = objectMapper.readValue(message.getPayload(), DeviceTelemetryMessage.class);

            saveVehiclePositionUseCase.execute(deviceId, telemetryMessage);
        } catch (Exception e) {
            log.warning("Rejected device telemetry on " + message.getTopic());
            log.warning(e.getMessage());
        }

        return message.ack();
    }
}
