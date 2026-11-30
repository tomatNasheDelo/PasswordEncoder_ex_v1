package ru.demo.passwordencoder.user;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User register(String username, String rawPassword) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new UsernameAlreadyExistsException("Username already exists: " + username);
        }
        User user = new User(username, passwordEncoder.encode(rawPassword));
        return userRepository.save(user);
    }

    @Transactional
    public User changePassword(Long userId, String newRawPassword) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + userId));
        user.changePasswordHash(passwordEncoder.encode(newRawPassword));
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public VerificationResult verify(String username, String rawPassword) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isEmpty()) {
            return new VerificationResult(false, rawPassword, null);
        }
        String storedHash = user.get().getPassword();
        return new VerificationResult(passwordEncoder.matches(rawPassword, storedHash), rawPassword, storedHash);
    }

    public record VerificationResult(boolean matches, String rawPassword, String storedHash) {
    }
}
