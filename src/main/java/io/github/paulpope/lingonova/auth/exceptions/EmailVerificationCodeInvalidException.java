package io.github.paulpope.lingonova.auth.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class EmailVerificationCodeInvalidException extends AuthException {
    public EmailVerificationCodeInvalidException(String message) {
        super(message);
    }
}
