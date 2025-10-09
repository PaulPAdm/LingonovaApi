package io.github.paulpope.lingonova.auth.exceptions;

import lombok.Getter;

@Getter
public class AuthException extends RuntimeException {

    public AuthException(String message) {
        super(message);
    }
}
