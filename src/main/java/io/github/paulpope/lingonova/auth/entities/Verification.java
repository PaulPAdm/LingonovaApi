package io.github.paulpope.lingonova.auth.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "verifications", schema = "auth")
public class Verification {
    @Id
    private Long id;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY )
    @JoinColumn(name = "id")
    private User user;

    @Column(name = "verified")
    private boolean verified;

    @Column(name = "verify_code_hash")
    private String verifyCodeHash;

    @Column(name = "last_sent_at")
    private Instant lastSentAt;
}
