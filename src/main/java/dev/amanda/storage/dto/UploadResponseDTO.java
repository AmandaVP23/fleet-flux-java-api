package dev.amanda.storage.dto;

import java.time.Instant;

public record UploadResponseDTO(String key, Instant expiresAt) {
}
