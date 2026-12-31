package dev.amanda.storage.exceptions;

import dev.amanda.infrastructure.shared.exception.ApiError;
import dev.amanda.infrastructure.shared.exception.BaseApiException;

public class StoredFileNotFoundException extends BaseApiException {
    public StoredFileNotFoundException() {
        super(ApiError.STORED_FILE_NOT_FOUND);
    }
}
