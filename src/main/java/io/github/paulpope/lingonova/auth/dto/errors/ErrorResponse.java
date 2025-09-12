package io.github.paulpope.lingonova.auth.dto.errors;

import java.time.Instant;

public record ErrorResponse(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path
) {
    public ErrorResponse {
        timestamp = Instant.now();
    }
}
