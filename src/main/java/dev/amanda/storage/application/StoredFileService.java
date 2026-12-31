package dev.amanda.storage.application;

import dev.amanda.infrastructure.storage.FileStorage;
import dev.amanda.storage.domain.FilePurpose;
import dev.amanda.storage.domain.StoredFile;
import dev.amanda.storage.domain.StoredFileRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@ApplicationScoped
@RequiredArgsConstructor
public class StoredFileService {

    private final StoredFileRepository storedFileRepository;
    private final FileStorage fileStorage;

    @Transactional
    public void makePermanent(String key, FilePurpose purpose, Long organizationId) {
        throw new UnsupportedOperationException("TODO");
    }

    @Transactional
    public void release(String key) {
        throw new UnsupportedOperationException("TODO");
    }

    @Transactional
    public void replace(String oldKey, String newKey, FilePurpose purpose, Long organizationId) {
        throw new UnsupportedOperationException("TODO");
    }

    @Transactional
    public void register(StoredFile storedFile) {
        storedFileRepository.persist(storedFile);
    }

    public String urlFor(String key) {
        throw new UnsupportedOperationException("TODO");
    }
}
