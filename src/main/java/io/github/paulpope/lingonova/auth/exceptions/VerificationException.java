package io.github.paulpope.lingonova.auth.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class VerificationException extends AuthException {
    public VerificationException(String message) {
        super(message);
    }
}
