package ru.demo.passwordencoder.api;

import java.time.Instant;

public record UserResponse(Long id, String username, String passwordHash, Instant createdAt) {
}
