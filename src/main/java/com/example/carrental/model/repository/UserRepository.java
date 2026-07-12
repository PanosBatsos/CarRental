package com.example.carrental.model.repository;

import com.example.carrental.model.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface UserRepository {
    public Optional<User> authenticate(String username, String password) throws SQLException;
    public List<User> loadAllUsers() throws SQLException;
    public void save(User user) throws SQLException;
    public void modify(User user) throws SQLException;
    public void deleteById(String id) throws SQLException;
}
