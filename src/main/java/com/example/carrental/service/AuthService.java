package com.example.carrental.service;

import com.example.carrental.model.User;
import com.example.carrental.model.repository.UserRepository;
import com.example.carrental.model.repository.UserRepositoryImpl;

import java.sql.SQLException;
import java.util.Optional;

public class AuthService {
    private final UserRepository userRepository;

    public AuthService() throws SQLException {
        this.userRepository = new UserRepositoryImpl();
    }

    public User login(String username, String password) throws SQLException {
        if (username == null || password == null) {
            return null;
        }

        Optional<User> userOptional = userRepository.authenticate(username, password);

        return userOptional.orElse(null);
    }
}
