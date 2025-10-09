package io.github.paulpope.lingonova.auth.entities;

import io.github.paulpope.lingonova.auth.exceptions.InvalidVerificationCodeException;
import io.github.paulpope.lingonova.auth.components.CodeHasher;
import io.github.paulpope.lingonova.core.exceptions.CoolDownException;
import jakarta.persistence.*;
import lombok.*;

import java.time.Duration;
import java.time.Instant;
import java.util.random.RandomGenerator;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "verifications", schema = "auth")
public class Verification {
    @Id
    private Long id;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY )
    @JoinColumn(name = "id")
    private User user;

    @Column(name = "verified",  nullable = false)
    private boolean verified;

    @Column(name = "verify_code_hash")
    private String codeHash;

    @Column(name = "last_sent_at")
    private Instant lastSentAt;

    public Verification(User user, boolean verified){
        this.user = user;
        this.verified = verified;
    }

    public void ensureCanResend(Instant now, Duration interval) {
        if (lastSentAt != null && lastSentAt.plus(interval).isAfter(now)) {
            throw new CoolDownException();
        }
    }

    public void issueNewCode(String code, Instant lastSentAt, CodeHasher codeHasher) {
        this.codeHash = codeHasher.encode(code);
        this.lastSentAt = lastSentAt;
    }

    public void verify(String rawCode, CodeHasher hasher) {
        if (codeHash == null || !hasher.matches(rawCode, codeHash)) {
            throw new InvalidVerificationCodeException();
        }
        this.verified = true;
        this.codeHash = null;
    }

    public void forceVerify() {
        this.verified = true;
        this.codeHash = null;
    }

    public static int generateRandomCode(){
        RandomGenerator random = RandomGenerator.of("SecureRandom");
        return 1000 + random.nextInt(9000);
    }
}
