package dev.amanda.storage.application;

import dev.amanda.infrastructure.storage.FileStorage;
import dev.amanda.storage.domain.FilePurpose;
import dev.amanda.storage.domain.StoredFile;
import dev.amanda.storage.domain.StoredFileRepository;
import dev.amanda.storage.exceptions.StoredFileNotFoundException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@ApplicationScoped
@RequiredArgsConstructor
public class StoredFileService {

    private final StoredFileRepository storedFileRepository;
    private final FileStorage fileStorage;

    public Optional<StoredFile> getByObjectKeyAndPurposeInOrganization(String objectKey, FilePurpose purpose, Long organizationId) {
        return storedFileRepository.getOptionalNonExpiredByObjectKeyAndPurposeInOrganization(objectKey, purpose, organizationId);
    }

    public StoredFile getNonExpiredByObjectKeyAndPurposeInOrganizationOrThrow(String objectKey, FilePurpose purpose, Long organizationId) {
        return storedFileRepository.getNonExpiredByObjectKeyAndPurposeInOrganizationOrThrow(objectKey, purpose, organizationId);
    }

    public List<StoredFile> listExpired() {
        return storedFileRepository.listExpired();
    }

    @Transactional
    public void makePermanent(String key, FilePurpose purpose, Long organizationId) {
        if (storedFileRepository.makePermanent(key, purpose, organizationId) == 0) {
            throw new StoredFileNotFoundException();
        }
    }

    // For files uploaded before their organization existed: assigns it while making them permanent
    @Transactional
    public void makePermanentForNewOrganization(String key, FilePurpose purpose, Long organizationId) {
        if (storedFileRepository.makePermanentForNewOrganization(key, purpose, organizationId) == 0) {
            throw new StoredFileNotFoundException();
        }
    }

    @Transactional
    public void release(String key) {
        if (storedFileRepository.expire(key) == 0) {
            throw new StoredFileNotFoundException();
        }
    }

    @Transactional
    public void replace(String oldKey, String newKey, FilePurpose purpose, Long organizationId) {
        if (Objects.equals(oldKey, newKey)) return;

        if (newKey != null) makePermanent(newKey, purpose, organizationId);
        if (oldKey != null) release(oldKey);
    }

    @Transactional
    public void register(StoredFile storedFile) {
        storedFileRepository.persist(storedFile);
    }

    @Transactional
    public void delete(Long id) {
        storedFileRepository.deleteById(id);
    }

    public String urlFor(String key) {
        throw new UnsupportedOperationException("TODO");
    }
}
