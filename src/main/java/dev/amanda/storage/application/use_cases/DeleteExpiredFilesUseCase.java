package dev.amanda.storage.application.use_cases;

import dev.amanda.infrastructure.storage.FileStorage;
import dev.amanda.storage.domain.StoredFileRepository;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;

@ApplicationScoped
@RequiredArgsConstructor
public class DeleteExpiredFilesUseCase {

    private final StoredFileRepository storedFileRepository;
    private final FileStorage fileStorage;

    // TODO add the quarkus-scheduler dependency, then @Scheduled(every = "1h")
    public void execute() {
        throw new UnsupportedOperationException("TODO");
    }
}
