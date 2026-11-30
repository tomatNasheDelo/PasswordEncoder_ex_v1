package ru.demo.passwordencoder.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangePasswordRequest(
        @NotBlank @Size(min = 1, max = 72) String newPassword
) {
}
