package ru.demo.passwordencoder.user;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BCryptPasswordEncoderTest {
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);

    @Test
    void sameRawPasswordGetsDifferentHashesAndBothCanBeMatched() {
        String firstHash = encoder.encode("secret123");
        String secondHash = encoder.encode("secret123");

        assertNotEquals(firstHash, secondHash);
        assertTrue(encoder.matches("secret123", firstHash));
        assertTrue(encoder.matches("secret123", secondHash));
    }
}
