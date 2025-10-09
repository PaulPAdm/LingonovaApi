package io.github.paulpope.lingonova.auth.exceptions;

public class InvalidVerificationCodeException extends AuthException {
    public InvalidVerificationCodeException() {
        super("Invalid verification code");
    }
}
