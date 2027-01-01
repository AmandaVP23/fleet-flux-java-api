package dev.amanda.storage.application.use_cases;

import dev.amanda.infrastructure.oidc.AuthContext;
import dev.amanda.infrastructure.shared.application.OrganizationAccessService;
import dev.amanda.infrastructure.storage.FileStorage;
import dev.amanda.storage.application.StoredFileService;
import dev.amanda.storage.application.ThumbnailGenerator;
import dev.amanda.storage.domain.FilePurpose;
import dev.amanda.storage.domain.StoredFile;
import dev.amanda.storage.dto.UploadResponseDTO;
import dev.amanda.storage.exceptions.OrganizationIdRequiredException;
import dev.amanda.storage.rest.valid_image.ImageTypeDetector;
import dev.amanda.user.domain.User;
import dev.amanda.user.domain.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

@ApplicationScoped
@RequiredArgsConstructor
public class UploadPhotoUseCase {

    private final UserRepository userRepository;
    private final FileStorage fileStorage;
    private final OrganizationAccessService organizationAccessService;
    private final StoredFileService storedFileService;
    private final ThumbnailGenerator thumbnailGenerator;

    @ConfigProperty(name = "storage.temporary-ttl", defaultValue = "PT1H")
    Duration temporaryTtl;

    public UploadResponseDTO execute(FileUpload file, FilePurpose purpose, Long organizationId, AuthContext authContext) {
        if (authContext.isSuperAdmin() && purpose.equals(FilePurpose.VEHICLE_PHOTO) && organizationId == null) {
            throw new OrganizationIdRequiredException();
        }

        Long finalOrgId = organizationAccessService.getOrganizationId(authContext, organizationId);

        User uploadByUser = userRepository.findByKeycloakIdOrThrow(authContext.getUserKeycloakId());

        String contentType = ImageTypeDetector.detectContentType(file.uploadedFile());

        StoredFile storedFile = new StoredFile();
        storedFile.setUploadedBy(uploadByUser.getId());
        storedFile.setPurpose(purpose);
        storedFile.setOrganizationId(finalOrgId);
        storedFile.setContentType(contentType);

        Instant expiresAt = Instant.now().plus(temporaryTtl);
        String objectKey = this.newObjectKey(purpose);
        storedFile.setExpiresAt(expiresAt);
        storedFile.setObjectKey(objectKey);

        var variants = thumbnailGenerator.generate(file.uploadedFile(), purpose, contentType);

        storedFileService.register(storedFile);
        fileStorage.put(objectKey, file.filePath(), contentType);

        variants.forEach((name, bytes) -> fileStorage.put(objectKey + "_" + name, bytes, contentType));

        return new UploadResponseDTO(objectKey, expiresAt);
    }

    private String newObjectKey(FilePurpose purpose) {
        String prefix = switch (purpose) {
            case VEHICLE_PHOTO -> "vehicle-photos";
            case USER_AVATAR -> "user-avatars";
        };

        return prefix + "/" + UUID.randomUUID();
    }
}
