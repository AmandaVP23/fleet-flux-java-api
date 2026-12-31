package dev.amanda.storage.domain;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.Instant;
import java.util.List;

@ApplicationScoped
public class StoredFileRepository implements PanacheRepository<StoredFile> {
    
    public int makePermanent(String objectKey, FilePurpose purpose, Long organizationId, Instant now) {
        throw new UnsupportedOperationException("TODO");
    }

    public int expire(String objectKey, Instant now) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<StoredFile> listExpired(Instant now) {
        throw new UnsupportedOperationException("TODO");
    }
}
