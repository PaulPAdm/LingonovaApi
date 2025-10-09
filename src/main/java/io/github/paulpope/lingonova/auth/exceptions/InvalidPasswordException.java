package io.github.paulpope.lingonova.auth.exceptions;

public class InvalidPasswordException extends AuthException {
    public InvalidPasswordException() {
        super("Invalid password");
    }
}
