package io.github.paulpope.temulang.auth.dto.errors;

import lombok.Data;
import java.time.Instant;

@Data
public class AuthError {
    private Instant timestamp = Instant.now();
    private final int status;
    private final String error;
    private final String message;
    private final String path;
}
