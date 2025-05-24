package io.github.paulpope.temulang;

import io.github.paulpope.temulang.auth.repositories.UsersRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TemulangApplication {

    public static void main(String[] args) {
        SpringApplication.run(TemulangApplication.class, args);
    }

    @Bean
    CommandLineRunner run(UsersRepository repo) {
        return args -> {
            repo.findAll().forEach(user -> System.out.println(user.getEmail()));
        };
    }

}
