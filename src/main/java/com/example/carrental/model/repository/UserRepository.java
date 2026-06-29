package com.example.carrental.model.repository;

import com.example.carrental.model.User;

import java.sql.SQLException;
import java.util.Optional;

public interface UserRepository {
    public Optional<User> authenticate(String username, String password) throws SQLException;
}
