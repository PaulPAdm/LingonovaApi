package io.github.paulpope.lingonova.auth.api.controlers;

import io.github.paulpope.lingonova.auth.api.dto.requests.LoginRequest;
import io.github.paulpope.lingonova.auth.api.dto.responses.LoginResponse;
import io.github.paulpope.lingonova.auth.api.dto.requests.RegisterRequest;
import io.github.paulpope.lingonova.auth.api.dto.requests.VerifyRequest;
import io.github.paulpope.lingonova.auth.api.dto.responses.MessageResponse;
import io.github.paulpope.lingonova.auth.usecases.commands.LoginCommand;
import io.github.paulpope.lingonova.auth.usecases.commands.ResendVerificationCodeCommand;
import io.github.paulpope.lingonova.auth.usecases.commands.SignUpUserCommand;
import io.github.paulpope.lingonova.auth.usecases.commands.VerifyUserCommand;
import io.github.paulpope.lingonova.auth.usecases.handlers.LoginHandler;
import io.github.paulpope.lingonova.auth.usecases.handlers.ResendVerificationCodeHandler;
import io.github.paulpope.lingonova.auth.usecases.handlers.SignUpUserHandler;
import io.github.paulpope.lingonova.auth.usecases.handlers.VerifyUserHandler;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//TODO: Refresh tokens
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final LoginHandler loginHandler;
    private final ResendVerificationCodeHandler resendVerificationCodeHandler;
    private final SignUpUserHandler signUpUserHandler;
    private final VerifyUserHandler verifyUserHandler;

    @PostMapping("/sign-up")
    public ResponseEntity<Void> signUp(@RequestBody RegisterRequest request) {
        val command = new SignUpUserCommand(request.email(), request.password());
        signUpUserHandler.handle(command);
        return ResponseEntity.accepted().build();
    }

    @PostMapping("/verification/verify")
    public ResponseEntity<Void> verify(@RequestBody VerifyRequest request) {
        val command = new VerifyUserCommand(request.email(), request.verifyCode());
        verifyUserHandler.handle(command);
        return ResponseEntity.accepted().build();
    }

    @PostMapping("/verification/resend-code")
    public ResponseEntity<Void> resendVerifyCode(@RequestParam String email) {
        val command = new ResendVerificationCodeCommand(email);
        resendVerificationCodeHandler.handle(command);
        return ResponseEntity.accepted().build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        val command = new LoginCommand(request.email(), request.password(), request.appType());
        String token = loginHandler.handle(command);
        return ResponseEntity.ok().body(new LoginResponse(request.email(), token));
    }
}
