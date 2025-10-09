package io.github.paulpope.lingonova.auth.exceptions;

public class UserAlreadyExistException extends AuthException {
    public UserAlreadyExistException() {
        super("User with this email already exists");
    }
}
