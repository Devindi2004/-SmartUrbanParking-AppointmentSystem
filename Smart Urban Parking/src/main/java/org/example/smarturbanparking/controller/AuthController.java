package org.example.smarturbanparking.controller;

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

    // Register
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return authService.register(user);
    }

    // Login
    @PostMapping("/login")
    public User login(@RequestParam String username,
                      @RequestParam String password) {
        return authService.login(username, password);
    }
}