package dev.amanda.storage.application.use_cases;

import dev.amanda.infrastructure.storage.FileStorage;
import dev.amanda.storage.application.StoredFileService;
import dev.amanda.storage.domain.StoredFile;
import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;

import java.util.logging.Level;

@Log
@ApplicationScoped
@RequiredArgsConstructor
public class DeleteExpiredFilesUseCase {

    private final StoredFileService storedFileService;
    private final FileStorage fileStorage;

    @Scheduled(every="1h")
    public void execute() {
        for (StoredFile file : storedFileService.listExpired()) {
            try {
                file.getPurpose().objectKeys(file.getObjectKey()).forEach(fileStorage::delete);
                storedFileService.delete(file.getId());
            } catch (RuntimeException e) {
                log.log(Level.SEVERE, "Failed to delete expired file " + file.getObjectKey(), e);
            }
        }
    }
}
