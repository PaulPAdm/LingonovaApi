package io.github.paulpope.lingonova.auth.repositories;

import io.github.paulpope.lingonova.auth.entities.Verification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VerificationsRepository extends JpaRepository<Verification, Long> {
    Optional<Verification> findByUserId(Long userId);
}

