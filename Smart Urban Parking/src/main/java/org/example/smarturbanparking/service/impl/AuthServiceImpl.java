package org.example.smarturbanparking.service.impl;

import org.example.smarturbanparking.dto.LoginResponse;
import org.example.smarturbanparking.entity.User;
import org.example.smarturbanparking.repository.UserRepository;
import org.example.smarturbanparking.security.JwtUtil;
import org.example.smarturbanparking.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // ================= REGISTER =================
    @Override
    public User register(User user) {

        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if (user.getRole() == null) {
            user.setRole(User.Role.USER);
        }

        return userRepository.save(user);
    }

    // ================= LOGIN =================
    @Override
    public LoginResponse login(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = String.valueOf(jwtUtil.generateToken(
                user.getUsername(),
                user.getRole().name()
        ));

        return new LoginResponse(
                token,
                user.getUsername(),
                user.getRole().name()
        );
    }
}