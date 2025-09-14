package io.github.paulpope.lingonova.auth.controlers;

import io.github.paulpope.lingonova.auth.dto.requests.LoginRequest;
import io.github.paulpope.lingonova.auth.dto.responses.LoginResponse;
import io.github.paulpope.lingonova.auth.dto.requests.RegisterRequest;
import io.github.paulpope.lingonova.auth.dto.requests.VerifyRequest;
import io.github.paulpope.lingonova.auth.dto.responses.RegisterResponse;
import io.github.paulpope.lingonova.auth.dto.responses.SendVerifyMailResponse;
import io.github.paulpope.lingonova.auth.dto.responses.VerifyResponse;
import io.github.paulpope.lingonova.auth.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

//TODO: Убрать try/catch из endPoint-ов
//TODO: Refresh tokens

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request) {
        return authService.signUp(request);
    }

    @PostMapping("/verification/verify")
    public VerifyResponse verify(@RequestBody VerifyRequest request) {
        return authService.verify(request);
    }

    @PostMapping("/verification/resend-code")
    public SendVerifyMailResponse resendVerifyCode(@RequestParam String email) {
        return authService.resendVerificationCode(email);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
