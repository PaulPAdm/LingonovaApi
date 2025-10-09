package io.github.paulpope.lingonova.auth.entities;

import io.github.paulpope.lingonova.auth.Role;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Collection;
import java.util.List;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "users", schema = "auth")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull
    @Column(name = "email", unique = true, nullable = false)
    private String email;

    @NonNull
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @NonNull
    @Column(name = "role", nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

    @Getter
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Verification verification;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return passwordHash;
    }

    @Override
    public String getUsername() {
        return email;
    }

    public void increaseRoleTo(Role role) {
        if (!getRole().equals(role)) {
            this.role = role;
        }
    }

    public static User createUser(String email, String passwordHash) {
        return createUser(email, passwordHash, Role.USER, false);
    }

    public static User createCreator(String email, String passwordHash) {
        return createUser(email, passwordHash, Role.CREATOR, true);
    }

    public static User createAdmin(String email, String passwordHash) {
        return createUser(email, passwordHash, Role.ADMIN, true);
    }

    private static User createUser(String email, String passwordHash, Role role, boolean isVerified) {
        val newUser = new User(
                email,
                passwordHash,
                role
        );
        newUser.verification = new Verification(newUser, isVerified);

        return newUser;
    }
}
