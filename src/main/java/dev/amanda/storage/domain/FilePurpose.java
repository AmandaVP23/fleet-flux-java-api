package dev.amanda.storage.domain;

import java.util.List;
import java.util.stream.Stream;

public enum FilePurpose {
    VEHICLE_PHOTO(List.of("thumb", "medium")),
    USER_AVATAR(List.of("thumb", "medium"));

    private final List<String> variants;

    FilePurpose(List<String> variants) {
        this.variants = variants;
    }

    public List<String> objectKeys(String objectKey) {
        return Stream.concat(
                Stream.of(objectKey),
                variants.stream().map(v -> objectKey + "_" + v)
        ).toList();
    }
}
