package org.example.smarturbanparking.service;

import org.example.smarturbanparking.entity.User;

public interface AuthService {

    User register(User user);

    User login(String username, String password);
}