package io.github.paulpope.lingonova.auth.repositories;

import io.github.paulpope.lingonova.auth.Role;
import io.github.paulpope.lingonova.auth.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsersRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
    Boolean existsByEmail(String email);
    List<User> findAllByRole(Role role);
}