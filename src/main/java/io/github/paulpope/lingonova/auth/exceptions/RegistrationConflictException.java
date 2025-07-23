package io.github.paulpope.lingonova.auth.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class RegistrationConflictException extends AuthException {
    public RegistrationConflictException(String message) {
        super(message);
    }
}
