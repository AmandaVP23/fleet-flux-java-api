package dev.amanda.storage.domain;

import java.util.List;
import java.util.stream.Stream;

public enum FilePurpose {
    VEHICLE_PHOTO("vehicle-photos", List.of("thumb", "medium")),
    USER_AVATAR("user-avatars", List.of("thumb", "medium"));

    private final String prefix;
    private final List<String> variants;

    FilePurpose(String prefix, List<String> variants) {
        this.prefix = prefix;
        this.variants = variants;
    }

    public String objectKey(String id) {
        return prefix + "/" + id;
    }

    public List<String> objectKeys(String id) {
        String key = objectKey(id);
        return Stream.concat(
                Stream.of(key),
                variants.stream().map(v -> key + "_" + v)
        ).toList();
    }
}
