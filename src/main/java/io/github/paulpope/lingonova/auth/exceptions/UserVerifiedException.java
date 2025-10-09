package io.github.paulpope.lingonova.auth.exceptions;

public class UserVerifiedException extends AuthException {
    public UserVerifiedException() {
        super("User is not verified");
    }
}
