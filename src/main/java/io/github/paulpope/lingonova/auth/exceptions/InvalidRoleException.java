package io.github.paulpope.lingonova.auth.exceptions;

public class InvalidRoleException extends AuthException {
    public InvalidRoleException() {
        super("Invalid role");
    }
}
