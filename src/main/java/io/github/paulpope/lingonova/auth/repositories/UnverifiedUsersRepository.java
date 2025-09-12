package io.github.paulpope.lingonova.auth.repositories;

import io.github.paulpope.lingonova.auth.entities.UnverifiedUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UnverifiedUsersRepository extends JpaRepository<UnverifiedUser, Long> {
    Optional<UnverifiedUser> findByEmail(String email);
    Boolean existsByEmail(String email);
    void deleteByEmail(String email);
}
