package dev.amanda.storage.domain;

import dev.amanda.infrastructure.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "stored_file")
@Getter
@Setter
public class StoredFile extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String objectKey;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FilePurpose purpose;

    @Column(nullable = false)
    private String contentType;

    @Column(nullable = false)
    private Long uploadedBy;

    private Long organizationId;

    private Instant expiresAt;
}
