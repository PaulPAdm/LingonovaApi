package io.github.paulpope.temulang.controlers;

import io.github.paulpope.temulang.dto.LoginRequest;
import io.github.paulpope.temulang.dto.RegisterRequest;
import io.github.paulpope.temulang.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("api/auth")
public class AuthController {
    private static final String REGISTER_SUCCESSFULLY = "Registered successfully";
    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request){
        try{
            authService.register(request);
            return ResponseEntity.ok(REGISTER_SUCCESSFULLY);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestParam LoginRequest request) throws Exception {
        String token = authService.login(request);
        return  ResponseEntity.ok(Map.of("token", token));
    }
}
