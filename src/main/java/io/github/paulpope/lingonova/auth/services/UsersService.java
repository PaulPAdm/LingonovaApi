package io.github.paulpope.lingonova.auth.services;

import io.github.paulpope.lingonova.auth.Role;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.repositories.UsersRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UsersService {
    private final AuthenticationManager authenticationManager;
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UsersService(AuthenticationManager authenticationManager ,UsersRepository usersRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(String email, String password, Role role) {
        var newUser = new User(
                email,
                passwordEncoder.encode(password),
                role
        );

        return usersRepository.save(newUser);
    }
    
    public User authenticate(String email, String password) {
        final Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
        return  (User) auth.getPrincipal();
    }

    public boolean existsByEmail(String email) {
        return usersRepository.existsByEmail(email);
    }

    public User getUserByEmail(String email) {
        return usersRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));
    }

    public void deleteUser(User unverifiedUser) {
        usersRepository.delete(unverifiedUser);
    }

    public void deleteUserByEmail(String email) {
        if (!usersRepository.existsByEmail(email)) {
            throw new RuntimeException("Пользователь для удаления не найден");
        }
        usersRepository.deleteByEmail(email);
    }

    public UserDetailsService userDetailsService() {
        return this::getUserByEmail;
    }

    public User getCurrentUser() {
        var username = SecurityContextHolder.getContext().getAuthentication().getName();
        return getUserByEmail(username);
    }
}
