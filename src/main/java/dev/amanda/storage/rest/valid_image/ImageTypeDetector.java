package dev.amanda.storage.rest.valid_image;

import org.apache.tika.Tika;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.Set;

public final class ImageTypeDetector {

    private static final Tika TIKA = new Tika();
    private static final Set<String> ALLOWED = Set.of("image/jpeg", "image/png", "image/webp");

    private ImageTypeDetector() {
    }

    public static String detectContentType(Path path) {
        try {
            String type = TIKA.detect(path);
            return ALLOWED.contains(type) ? type : null;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
