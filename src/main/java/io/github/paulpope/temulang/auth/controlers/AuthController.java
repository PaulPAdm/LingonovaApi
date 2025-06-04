package io.github.paulpope.temulang.auth.controlers;

import io.github.paulpope.temulang.auth.dto.LoginRequest;
import io.github.paulpope.temulang.auth.dto.RegisterRequest;
import io.github.paulpope.temulang.auth.dto.VerifyRequest;
import io.github.paulpope.temulang.auth.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

//TODO: Создать @ExceptionHandler для своих скастомных ошибок
//TODO: Убрать try/catch из endPoint-ов
//TODO: Отправлять понятную ошибку с телом (Не знаю точно. Нужно посмотреть как это делается)

@Controller
@RequestMapping("api/auth")
public class AuthController {
    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            authService.signUp(request);
            return ResponseEntity.ok("Registered successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verify(@RequestBody VerifyRequest request) {
        try {
            authService.verifyAccount(request);
            return ResponseEntity.ok("Verified successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/send-verification-code")
    public ResponseEntity<?> sendVerifyCode(@RequestParam String email) {
        try {
            authService.sendVerificationCode(email);
            return ResponseEntity.ok("Verification code sent successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request){
        try {
            var response = authService.login(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
