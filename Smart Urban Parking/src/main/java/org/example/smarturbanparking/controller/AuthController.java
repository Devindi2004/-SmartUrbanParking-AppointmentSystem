package org.example.smarturbanparking.controller;

import org.example.smarturbanparking.dto.LoginResponse;
import org.example.smarturbanparking.entity.User;
import org.example.smarturbanparking.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return authService.register(user);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody User user) {
        return authService.login(
                user.getUsername(),
                user.getPassword()
        );
    }
}