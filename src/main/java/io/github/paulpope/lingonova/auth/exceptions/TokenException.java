package io.github.paulpope.lingonova.auth.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class TokenException extends AuthException {
    public TokenException(String message) {
        super(message);
    }
}
