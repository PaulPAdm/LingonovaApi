package io.github.paulpope.lingonova.core;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailService {
    private final JavaMailSender mailSender;

    public void sendVerificationMail(String userEmail, String code) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(userEmail);
        message.setSubject("Подтверждение регистрации");
        message.setText("Ваш код подтверждения: " + code);
        message.setFrom("temulangapp@gmail.com");
        mailSender.send(message);
    }

    public void sendAdminRegistrationRequest(String superAdminEmail,
                                             String newAdminEmail,
                                             String code) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(superAdminEmail);
        message.setSubject("Запрос на регистрацию администратора");
        message.setText(
                "Поступил запрос на регистрацию администратора.\n\n" +
                        "Email кандидата: " + newAdminEmail + "\n" +
                        "Код подтверждения: " + code + "\n\n" +
                        "Используйте этот код для подтверждения или отклоните запрос."
        );
        message.setFrom("temulangapp@gmail.com");
        mailSender.send(message);
    }
}
