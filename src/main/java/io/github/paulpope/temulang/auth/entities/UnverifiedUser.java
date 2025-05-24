package io.github.paulpope.temulang.auth.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "unverified_users")
public class UnverifiedUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String email;

    @Column(name = "password_hash")
    private String passwordHash;
    @Column(name = "verification_code")
    private String verificationCode;
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public static UnverifiedUserBuilder builder() {
        return new UnverifiedUserBuilder();
    }

    protected UnverifiedUser() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getVerificationCode() {
        return verificationCode;
    }

    public void setVerificationCode(String verificationCode) {
        this.verificationCode = verificationCode;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static class UnverifiedUserBuilder {
        private int id;
        private String email;
        private String passwordHash;
        private String verificationCode;
        private LocalDateTime createdAt;

        public UnverifiedUserBuilder setEmail(String email) {
            this.email = email;
            return this;
        }

        public UnverifiedUserBuilder setPasswordHash(String passwordHash) {
            this.passwordHash = passwordHash;
            return this;
        }

        public UnverifiedUserBuilder setVerificationCode(String verificationCode) {
            this.verificationCode = verificationCode;
            return this;
        }

        public UnverifiedUserBuilder setCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public UnverifiedUser build() {
            var unverifiedUser = new UnverifiedUser();
            unverifiedUser.setId(id);
            unverifiedUser.setEmail(email);
            unverifiedUser.setPasswordHash(passwordHash);
            unverifiedUser.setVerificationCode(verificationCode);
            unverifiedUser.setCreatedAt(createdAt);
            return unverifiedUser;
        }
    }
}
