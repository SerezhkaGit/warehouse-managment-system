package com.warehouse.service;

import com.warehouse.model.User;
import com.warehouse.repositoty.UserRepository;


public class AuthService {
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean authenticate(String login, String password) {
        User user = userRepository.findByLogin(login);

        if (user == null) {
            return false;
        }

        return user.getPassword().equals(password);
    }

}
