package io.github.paulpope.lingonova;

import io.github.paulpope.lingonova.auth.repositories.UsersRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LingonovaApplication {

    public static void main(String[] args) {
        SpringApplication.run(LingonovaApplication.class, args);
    }

    @Bean
    CommandLineRunner run(UsersRepository repo) {
        return args -> {
            repo.findAll().forEach(user -> System.out.println(user.getEmail()));
        };
    }

}
