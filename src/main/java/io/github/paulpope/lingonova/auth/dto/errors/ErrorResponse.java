package io.github.paulpope.lingonova.auth.dto.errors;

import lombok.Data;
import java.time.Instant;

@Data
public class ErrorResponse {
    private Instant timestamp = Instant.now();
    private final int status;
    private final String error;
    private final String message;
    private final String path;
}
