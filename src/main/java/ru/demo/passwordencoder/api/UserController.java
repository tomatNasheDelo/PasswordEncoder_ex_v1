package ru.demo.passwordencoder.api;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.demo.passwordencoder.user.User;
import ru.demo.passwordencoder.user.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponse register(@Valid @RequestBody RegisterUserRequest request) {
        return toResponse(userService.register(request.username(), request.password()));
    }

    @PostMapping("/{id}/change-password")
    public UserResponse changePassword(@PathVariable Long id,
                                       @Valid @RequestBody ChangePasswordRequest request) {
        return toResponse(userService.changePassword(id, request.newPassword()));
    }

    @PostMapping("/verify")
    public VerifyPasswordResponse verify(@Valid @RequestBody VerifyPasswordRequest request) {
        UserService.VerificationResult result = userService.verify(request.username(), request.password());
        return new VerifyPasswordResponse(result.matches(), result.rawPassword(), result.storedHash());
    }

    private static UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getPassword(), user.getCreatedAt());
    }
}
