package io.github.paulpope.temulang.repositories;

import io.github.paulpope.temulang.entities.UnverifiedUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UnverifiedUsersRepository extends JpaRepository<UnverifiedUser,Long> {
    Optional<UnverifiedUser> findByEmail(String email);
    Boolean existsByEmail(String email);
}
