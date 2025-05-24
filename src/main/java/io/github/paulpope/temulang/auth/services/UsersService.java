package io.github.paulpope.temulang.auth.services;

import io.github.paulpope.temulang.auth.entities.UnverifiedUser;
import io.github.paulpope.temulang.auth.entities.User;
import io.github.paulpope.temulang.auth.repositories.UnverifiedUsersRepository;
import io.github.paulpope.temulang.auth.repositories.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsersService {
    private final UsersRepository usersRepository;
    private final UnverifiedUsersRepository unverifiedUsersRepository;

    @Autowired
    public UsersService(UsersRepository usersRepository, UnverifiedUsersRepository unverifiedUsersRepository) {
        this.usersRepository = usersRepository;
        this.unverifiedUsersRepository = unverifiedUsersRepository;
    }

    public UnverifiedUser createUnverifiedUser(UnverifiedUser unverifiedUser) {
        if (usersRepository.existsByEmail(unverifiedUser.getEmail())) {
            throw new RuntimeException("Пользователь с таким email уже зарегистрирован");
        }
        if ( unverifiedUsersRepository.existsByEmail(unverifiedUser.getEmail())) {
            updateUnverifiedUser(unverifiedUser);
        }

        return unverifiedUsersRepository.save(unverifiedUser);
    }

    public User verifyUser(UnverifiedUser unverifiedUser) {
        if (usersRepository.existsByEmail(unverifiedUser.getEmail())) {
            throw new RuntimeException("Пользователь с таким email уже верифицирован");
        }
        if (!unverifiedUsersRepository.existsByEmail(unverifiedUser.getEmail())) {
            throw new RuntimeException("Пользователь c таким email еще не зарегистрирован");
        }

        var user = User.builder()
                .setEmail(unverifiedUser.getEmail())
                .setPasswordHash(unverifiedUser.getPasswordHash())
                .createUser();

        unverifiedUsersRepository.delete(unverifiedUser);
        return usersRepository.save(user);
    }

    public User getUserByEmail(String email) {
        return usersRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));
    }

    public UnverifiedUser getUnverifiedUserByEmail(String email) {
        return unverifiedUsersRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Не верифицированный пользователь не найден"));
    }

    public UserDetailsService userDetailsService() {
        return this::getUserByEmail;
    }

    public UnverifiedUser updateUnverifiedUser(UnverifiedUser unverifiedUser) {
        var oldUnverifiedUser = unverifiedUsersRepository.findByEmail(unverifiedUser.getEmail());

        if (oldUnverifiedUser.isEmpty()) {
            throw new RuntimeException("Пользователь с таким email не найден");
        }

        unverifiedUser.setId(oldUnverifiedUser.get().getId());

        return unverifiedUsersRepository.save(unverifiedUser);
    }

    public User getCurrentUser() {
        var username = SecurityContextHolder.getContext().getAuthentication().getName();
        return getUserByEmail(username);
    }
}
