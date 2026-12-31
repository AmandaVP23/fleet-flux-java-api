package dev.amanda.storage.rest.valid_image;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.jboss.resteasy.reactive.multipart.FileUpload;

public class ValidImageValidator implements ConstraintValidator<ValidImage, FileUpload> {

    private static final long MAX_BYTES = 5 * 1024 * 1024;

    @Override
    public boolean isValid(FileUpload file, ConstraintValidatorContext context) {
        if (file == null) {
            return true; // should use @NotNull if needed
        }

        return file.size() <= MAX_BYTES
                && ImageTypeDetector.detectContentType(file.uploadedFile()) != null;
    }
}
