package com.example.carrental.service;

import com.example.carrental.model.User;
import com.example.carrental.model.repository.UserRepository;
import com.example.carrental.model.repository.UserRepositoryImpl;

import java.sql.SQLException;
import java.util.List;

public class UserService {
    private final UserRepository userRepository;

    public UserService() throws SQLException {
        this.userRepository = new UserRepositoryImpl();
    }

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> loadAllUsers() throws SQLException {
        return userRepository.loadAllUsers();
    }

    public void save(User user) throws SQLException {
        userRepository.save(user);
    }

    public void modify(User user) throws SQLException {
        userRepository.modify(user);
    }

    public void deleteById(String id) throws SQLException {
        userRepository.deleteById(id);
    }
}
