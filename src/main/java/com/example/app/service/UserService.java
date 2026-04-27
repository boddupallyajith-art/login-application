package com.example.app.service;

import com.example.app.entity.User;
import com.example.app.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void createUserIfNotExists(String username, String rawPassword, String role) {
        if (userRepository.existsByUsername(username)) {
            userRepository.findByUsername(username)
                    .orElseThrow(() -> new IllegalStateException("User exists but cannot be loaded: " + username));
            return;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(role);
        user.setEnabled(true);

        userRepository.save(user);
    }
}
