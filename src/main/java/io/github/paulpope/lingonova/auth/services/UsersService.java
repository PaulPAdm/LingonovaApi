package io.github.paulpope.lingonova.auth.services;

import io.github.paulpope.lingonova.auth.Role;
import io.github.paulpope.lingonova.auth.entities.UnverifiedUser;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.exceptions.RegistrationConflictException;
import io.github.paulpope.lingonova.auth.repositories.UnverifiedUsersRepository;
import io.github.paulpope.lingonova.auth.repositories.UsersRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Transactional
public class UsersService {
    private final UsersRepository verifiedUsersRepository;
    private final UnverifiedUsersRepository unverifiedUsersRepository;

    @Autowired
    public UsersService(UsersRepository verifiedUsersRepository, UnverifiedUsersRepository unverifiedUsersRepository) {
        this.verifiedUsersRepository = verifiedUsersRepository;
        this.unverifiedUsersRepository = unverifiedUsersRepository;
    }

    public UnverifiedUser createUnverifiedUser(UnverifiedUser unverifiedUser) {
        if (verifiedUsersRepository.existsByEmail(unverifiedUser.getEmail())) {
            throw new RegistrationConflictException("Пользователь с таким email уже зарегистрирован");
        }
        if (unverifiedUsersRepository.existsByEmail(unverifiedUser.getEmail())) {
            throw new RegistrationConflictException("Не верифицированный пользователь уже существует");
        }

        return unverifiedUsersRepository.save(unverifiedUser);
    }

    public void deleteUnverifiedUser(UnverifiedUser unverifiedUser) {
        unverifiedUsersRepository.delete(unverifiedUser);
    }

    public void deleteUnverifiedUserByEmail(String email) {
        if (!unverifiedUsersRepository.existsByEmail(email)) {
            throw new RuntimeException("Не верифицированный пользователь для удаления не найден");
        }
        unverifiedUsersRepository.deleteByEmail(email);
    }

    public User createVerifiedUser(UnverifiedUser unverifiedUser) {
        if (verifiedUsersRepository.existsByEmail(unverifiedUser.getEmail())) {
            throw new RegistrationConflictException("Пользователь с таким email уже зарегистрирован");
        }

        if (!unverifiedUsersRepository.existsByEmail(unverifiedUser.getEmail())) {
            throw new RegistrationConflictException("Пользователь c таким email еще не зарегистрирован");
        }

        var user = User.builder()
                .email(unverifiedUser.getEmail())
                .passwordHash(unverifiedUser.getPasswordHash())
                .role(Role.USER)
                .build();

        return verifiedUsersRepository.save(user);
    }

    public User createAdministrator(User user) {
        if (verifiedUsersRepository.existsByEmail(user.getEmail())) {
            throw new RegistrationConflictException("Пользователь с таким email уже зарегистрирован");
        }

        user.setRole(Role.ADMIN);
        return verifiedUsersRepository.save(user);
    }

    public void deleteVerifiedUser(User user) {
        verifiedUsersRepository.delete(user);
    }

    public void deleteVerifiedUserByEmail(String email) {
        if (!unverifiedUsersRepository.existsByEmail(email)) {
            throw new RuntimeException("Пользователь для удаления не найден");
        }

        verifiedUsersRepository.deleteByEmail(email);
    }

    public boolean isUserVerified(String email) {
        return verifiedUsersRepository.existsByEmail(email);
    }

    public User getUserByEmail(String email) {
        return verifiedUsersRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));
    }

    public boolean isUserInVerifyingProcess(String email) {
        return unverifiedUsersRepository.existsByEmail(email);
    }

    public UnverifiedUser getUnverifiedUserByEmail(String email) {
        return unverifiedUsersRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Не верифицированный пользователь не найден"));
    }

    public UserDetailsService userDetailsService() {
        return this::getUserByEmail;
    }

    public UnverifiedUser updateUnverifiedUser(UnverifiedUser unverifiedUser) {
        Optional<UnverifiedUser> oldUnverifiedUser = unverifiedUsersRepository.findByEmail(unverifiedUser.getEmail());

        if (oldUnverifiedUser.isEmpty()) {
            throw new RegistrationConflictException("Пользователь с таким email не найден");
        }

        unverifiedUser.setId(oldUnverifiedUser.get().getId());

        return unverifiedUsersRepository.save(unverifiedUser);
    }

    public User getCurrentUser() {
        var username = SecurityContextHolder.getContext().getAuthentication().getName();
        return getUserByEmail(username);
    }
}
