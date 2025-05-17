package io.github.paulpope.temulang;

import io.github.paulpope.temulang.services.MailSenderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest
public class MailSenderServiceTest {

    @Autowired
    MailSenderService mailSenderService;

    @Test
    void testSendVerificationCode() {
        String testEmail = "pavel.p1112@gmail.com";
        String testCode = "1234";

        assertDoesNotThrow(() -> mailSenderService.sendVerificationMail(testEmail, testCode));
    }
}
