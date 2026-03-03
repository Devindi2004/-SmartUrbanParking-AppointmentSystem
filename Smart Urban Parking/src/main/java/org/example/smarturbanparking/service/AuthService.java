package org.example.smarturbanparking.service;

import org.example.smarturbanparking.dto.LoginResponse;
import org.example.smarturbanparking.entity.User;

public interface AuthService {

    User register(User user);

    LoginResponse login(String username, String password);
}