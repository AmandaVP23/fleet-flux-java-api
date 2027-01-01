package dev.amanda.storage.domain;

import dev.amanda.storage.exceptions.StoredFileNotFoundException;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class StoredFileRepository implements PanacheRepository<StoredFile> {
    
    public int makePermanent(String objectKey, FilePurpose purpose, Long organizationId) {
        return update("expiresAt = null where objectKey = ?1 and purpose = ?2 " +
                        "and organizationId = ?3 and expiresAt > ?4",
                objectKey, purpose, organizationId, Instant.now());
    }

    public int makePermanentForNewOrganization(String objectKey, FilePurpose purpose, Long organizationId) {
        return update("expiresAt = null, organizationId = ?1 where objectKey = ?2 and purpose = ?3 " +
                        "and organizationId is null and expiresAt > ?4",
                organizationId, objectKey, purpose, Instant.now());
    }

    public Optional<StoredFile> getOptionalNonExpiredByObjectKeyAndPurposeInOrganization(String objectKey, FilePurpose purpose, Long organizationId) {
        return find("where objectKey = ?1 and purpose = ?2 and organizationId = ?3 and (expiresAt is null or expiresAt > ?4)", objectKey, purpose, organizationId, Instant.now()).firstResultOptional();
    }

    public StoredFile getNonExpiredByObjectKeyAndPurposeInOrganizationOrThrow(String objectKey, FilePurpose purpose, Long organizationId) {
        return find("where objectKey = ?1 and purpose = ?2 and organizationId = ?3 and (expiresAt is null or expiresAt > ?4)", objectKey, purpose, organizationId, Instant.now())
                .firstResultOptional()
                .orElseThrow(StoredFileNotFoundException::new);
    }

    public int expire(String objectKey) {
        return update("expiresAt = ?1 where objectKey = ?2",
                Instant.now(), objectKey);
    }

    public List<StoredFile> listExpired() {
        return find("expiresAt <= ?1", Instant.now()).list();
    }
}
