package ru.demo.passwordencoder.api;

public record VerifyPasswordResponse(boolean matches, String rawPassword, String storedHash) {
}
