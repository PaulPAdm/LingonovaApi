package io.github.paulpope.lingonova.core.exceptions;

public class CoolDownException extends RuntimeException {
    public CoolDownException() {
        super("Your requests too frequently has been sent to the server. Please try again later.");
    }
}
