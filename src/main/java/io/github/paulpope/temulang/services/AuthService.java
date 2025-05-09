package io.github.paulpope.temulang.services;

import io.github.paulpope.temulang.dto.LoginRequest;
import io.github.paulpope.temulang.dto.RegisterRequest;
import io.github.paulpope.temulang.entities.User;
import io.github.paulpope.temulang.repositories.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private static final String EMAIL_ALREADY_REGISTERED = "Email already registered";
    private final UsersRepository usersRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Autowired
    public AuthService(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.jwtService = new JwtService();
    }

    public void register(RegisterRequest request) throws Exception {
        if (usersRepository.findByEmail(request.getEmail()).isPresent()){
            throw new Exception(EMAIL_ALREADY_REGISTERED);
        }
        var user = new User();
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));

        usersRepository.save(user);
    }

    public String login(LoginRequest request) throws Exception {
        var userOpt = usersRepository.findByEmail(request.getEmail());

        if (userOpt.isEmpty()){
            throw new Exception("Invalid credentials");
        }

        var user = userOpt.get();

        if(!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())){
            throw new Exception("Invalid credentials");
        }
        return jwtService.generateToken(user.getEmail());
    }
}
