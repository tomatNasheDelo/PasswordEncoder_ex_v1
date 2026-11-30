package ru.demo.passwordencoder.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record VerifyPasswordRequest(
        @NotBlank @Size(max = 100) String username,
        @NotBlank @Size(min = 1, max = 72) String password
) {
}
