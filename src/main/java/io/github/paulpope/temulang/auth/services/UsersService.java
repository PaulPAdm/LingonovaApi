package io.github.paulpope.temulang.auth.services;

import io.github.paulpope.temulang.auth.entities.UnverifiedUser;
import io.github.paulpope.temulang.auth.entities.User;
import io.github.paulpope.temulang.auth.repositories.UnverifiedUsersRepository;
import io.github.paulpope.temulang.auth.repositories.UsersRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

//TODO проброс ошибок в сигнатуру методов
//TODO: Создать кастомные ошибки.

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
            throw new RuntimeException("Пользователь с таким email уже зарегистрирован");
        }
        if ( unverifiedUsersRepository.existsByEmail(unverifiedUser.getEmail())) {
            updateUnverifiedUser(unverifiedUser); //TODO Выброс ошибки и обработка ее в AuthService
        }

        return unverifiedUsersRepository.save(unverifiedUser);
    }

    public User verifyUser(UnverifiedUser unverifiedUser) {
        if (verifiedUsersRepository.existsByEmail(unverifiedUser.getEmail())) {
            throw new RuntimeException("Пользователь с таким email уже верифицирован");
        }
        if (!unverifiedUsersRepository.existsByEmail(unverifiedUser.getEmail())) {
            throw new RuntimeException("Пользователь c таким email еще не зарегистрирован");
        }

        var user = User.builder()
                .setEmail(unverifiedUser.getEmail())
                .setPasswordHash(unverifiedUser.getPasswordHash())
                .createUser();

        unverifiedUsersRepository.deleteByEmail(unverifiedUser.getEmail());
        return verifiedUsersRepository.save(user);
    }

    public User getUserByEmail(String email) {
        return verifiedUsersRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));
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
