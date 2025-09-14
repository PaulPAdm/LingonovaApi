package io.github.paulpope.lingonova.auth.services;

import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.entities.Verification;
import io.github.paulpope.lingonova.auth.exceptions.VerificationException;
import io.github.paulpope.lingonova.auth.repositories.VerificationsRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class VerificationService {
    private final VerificationsRepository verifications;
    private final PasswordEncoder passwordEncoder;

    // одна попытка раз в 5 минут
    private static final Duration RESEND_INTERVAL = Duration.ofMinutes(5);

    /** Сгенерировать новый код */
    @Transactional
    public String issue(User user) {
        Verification v = verifications.findById(user.getId())
                .orElseGet(() -> {
                    Verification nv = new Verification();
                    nv.setUser(user);
                    return nv;
                });

        String code = generateCode();
        v.setVerifyCodeHash(passwordEncoder.encode(code));
        v.setLastSentAt(Instant.now());

        verifications.save(v);
        return code; // вернуть «сырой» код для отправки
    }

    /** Повторная отправка кода (не чаще, чем раз в 5 минут) */
    @Transactional
    public String resend(User user) {
        Verification v = verifications.findById(user.getId())
                .orElseThrow(() -> new VerificationException("No verification record"));

        if (v.getLastSentAt() != null &&
                v.getLastSentAt().plus(RESEND_INTERVAL).isAfter(Instant.now())) {
            throw new VerificationException("Resend too soon");
        }

        String code = generateCode();
        v.setVerifyCodeHash(passwordEncoder.encode(code));
        v.setLastSentAt(Instant.now());

        verifications.save(v);
        return code;
    }

    /** Проверка введённого кода */
    @Transactional
    public void verify(User user, String code) throws VerificationException {
        Verification v = verifications.findById(user.getId())
                .orElseThrow(() -> new VerificationException("No verification record"));

        if (!passwordEncoder.matches(code, v.getVerifyCodeHash())) {
            throw new VerificationException("Invalid verification code");
        }

        v.setVerified(true);
        verifications.save(v);
    }

    private String generateCode() {
        int n = ThreadLocalRandom.current().nextInt(100000, 999999);
        return String.valueOf(n);
    }
}

