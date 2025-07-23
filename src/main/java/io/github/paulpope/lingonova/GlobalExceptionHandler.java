package io.github.paulpope.lingonova;

import io.github.paulpope.lingonova.auth.dto.errors.AuthError;
import io.github.paulpope.lingonova.auth.exceptions.EmailVerificationCodeInvalidException;
import io.github.paulpope.lingonova.auth.exceptions.InvalidTokenException;
import io.github.paulpope.lingonova.auth.exceptions.RegistrationConflictException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidTokenException.class)
    public ResponseEntity<AuthError> handleAuthException(InvalidTokenException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                new AuthError(
                        HttpStatus.UNAUTHORIZED.value(),
                        HttpStatus.UNAUTHORIZED.getReasonPhrase(),
                        e.getMessage(),
                        request.getRequestURI()
                )
        );
    }

    @ExceptionHandler(RegistrationConflictException.class)
    public ResponseEntity<AuthError> handleRegistrationConflictException(RegistrationConflictException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new AuthError(
                        HttpStatus.CONFLICT.value(),
                        HttpStatus.CONFLICT.getReasonPhrase(),
                        e.getMessage(),
                        request.getRequestURI()
                )
        );
    }

    @ExceptionHandler(EmailVerificationCodeInvalidException.class)
    public ResponseEntity<AuthError> handleEmailVerificationCodeInvalidException(EmailVerificationCodeInvalidException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new AuthError(
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        e.getMessage(),
                        request.getRequestURI()
                )
        );
    }
}