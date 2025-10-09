package io.github.paulpope.lingonova.auth.components;

import io.github.paulpope.lingonova.auth.Role;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.repositories.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class SuperAdminBootstrap implements ApplicationRunner {
    private final Environment environment;
    private final UsersRepository usersRepository;

    @Override
    public void run(ApplicationArguments args) {
        String email = environment.getProperty("SUPER_ADMIN_EMAIL");
        String password = environment.getProperty("SUPER_ADMIN_PASSWORD");

        signUpSuperAdmin(email, password);
    }

    private void signUpSuperAdmin(String email, String password) {
        if (email == null || password == null) {
            throw new RuntimeException("Super admin email or password is required");
        }

        if (usersRepository.existsByEmail(email)) {
            var user = usersRepository.findByEmail(email).orElseThrow(RuntimeException::new);

            if(!user.getRole().equals(Role.SUPER_ADMIN)) {
                user.increaseRoleTo(Role.SUPER_ADMIN);
            }

            if(!user.getVerification().isVerified()){
                user.getVerification().forceVerify();
            }

            usersRepository.save(user);
        } else {
            User user = User.createAdmin(email, password);
            user.increaseRoleTo(Role.SUPER_ADMIN);
            usersRepository.save(user);
        }
    }
}
