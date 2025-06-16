package io.github.paulpope.temulang.auth.controlers;

import io.github.paulpope.temulang.auth.dto.requests.LoginRequest;
import io.github.paulpope.temulang.auth.dto.responses.LoginResponse;
import io.github.paulpope.temulang.auth.dto.requests.RegisterRequest;
import io.github.paulpope.temulang.auth.dto.requests.VerifyRequest;
import io.github.paulpope.temulang.auth.dto.responses.RegisterResponse;
import io.github.paulpope.temulang.auth.dto.responses.VerifyResponse;
import io.github.paulpope.temulang.auth.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

//TODO: Убрать try/catch из endPoint-ов
//TODO: Refresh tokens

@RestController
@RequestMapping("api/auth")
public class AuthController {
    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/verify")
    public VerifyResponse verify(@RequestBody VerifyRequest request) {
       return authService.verifyAccount(request);
    }

    @PostMapping("/send-verification-code")
    public ResponseEntity<Void> sendVerifyCode(@RequestParam String email) {
        authService.sendVerificationCode(email);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
