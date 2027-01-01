package dev.amanda.storage.application;

import com.sksamuel.scrimage.ImmutableImage;
import com.sksamuel.scrimage.nio.ImageWriter;
import com.sksamuel.scrimage.nio.JpegWriter;
import com.sksamuel.scrimage.nio.PngWriter;
import com.sksamuel.scrimage.webp.WebpWriter;
import dev.amanda.storage.domain.FilePurpose;
import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.Map;

@ApplicationScoped
public class ThumbnailGenerator {
    public Map<String, byte[]> generate(Path source, FilePurpose purpose, String contentType) {
        try {
            ImmutableImage image = ImmutableImage.loader().fromPath(source);
            ImageWriter writer = getWriterFor(contentType);

            return switch (purpose) {
                case USER_AVATAR -> {
                    // don't upscale avatars smaller than the medium size
                    int mediumSide = Math.min(512, Math.min(image.width, image.height));
                    yield Map.of(
                            "thumb", image.cover(128, 128).bytes(writer),
                            "medium", image.cover(mediumSide, mediumSide).bytes(writer));
                }
                case VEHICLE_PHOTO -> Map.of(
                        "thumb", image.cover(320, 240).bytes(writer),
                        "medium", image.bound(800, 800).bytes(writer));
            };
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private ImageWriter getWriterFor(String contentType) {
        return switch (contentType) {
            case "image/jpeg" -> new JpegWriter().withCompression(80);
            case "image/png" -> PngWriter.MaxCompression;
            case "image/webp" -> WebpWriter.DEFAULT;
            default -> throw new IllegalArgumentException("Unsupported content type: " + contentType);
        };
    }
}
