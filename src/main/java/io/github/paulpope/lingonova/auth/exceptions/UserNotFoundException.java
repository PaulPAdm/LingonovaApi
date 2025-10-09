package io.github.paulpope.lingonova.auth.exceptions;

public class UserNotFoundException extends AuthException {
    public UserNotFoundException() {
        super("User with this email does not exist");
    }
}
