package com.example.carrental.model.repository;

import com.example.carrental.model.Role;
import com.example.carrental.model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepositoryImpl implements UserRepository {
    private final DatabaseConnection databaseConnection;

    public UserRepositoryImpl() throws SQLException {
        this.databaseConnection = DatabaseConnection.getInstance();
    }

    @Override
    public Optional<User> authenticate(String username, String password) throws SQLException {
        String sqlQuery = "SELECT * FROM Users WHERE username = ? AND password = ?";

        try {
            Connection connection = databaseConnection.getConnection();

            try(PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
               statement.setString(1, username);
               statement.setString(2, password);

               try (ResultSet resultSet = statement.executeQuery()) {
                   if (resultSet.next()) {
                       User user = new User();
                       user.setId(resultSet.getString("id"));
                       user.setUsername(resultSet.getString("username"));
                       user.setPassword(resultSet.getString("password"));
                       String role = resultSet.getString("role");
                       user.setRole(Role.valueOf(role.toUpperCase()));

                       Timestamp timestamp = resultSet.getTimestamp("created_at");
                       if (timestamp != null) {
                           user.setCreatedAt(timestamp.toLocalDateTime());
                       }

                       return Optional.of(user);
                   }
               }
            }
        } catch (SQLException e) {
            System.err.println("Error at authentication: " + e.getMessage());
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public List<User> loadAllUsers() throws SQLException {
        List<User> users = new ArrayList<>();
        String sqlQuery = "SELECT id, username, role, created_at FROM Users";

        Connection connection = databaseConnection.getConnection();

        try(PreparedStatement statement = connection.prepareStatement(sqlQuery);
            ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                User user = new User();
                user.setId(resultSet.getString("id"));
                user.setUsername(resultSet.getString("username"));

                String role = resultSet.getString("role");
                user.setRole(Role.valueOf(role.toUpperCase()));

                Timestamp timestamp = resultSet.getTimestamp("created_at");
                if (timestamp != null) {
                    user.setCreatedAt(timestamp.toLocalDateTime());
                }

                users.add(user);
            }
            return users;
        }
    }

    @Override
    public void save(User user) throws SQLException {
        String sqlQuery = "INSERT INTO Users (id, username, password, role) VALUES (UUID(), ?, ?, ?)";

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)){
            statement.setString(1, user.getUsername());
            statement.setString(2, user.getPassword());
            statement.setString(3, user.getRole().name());
            statement.executeUpdate();
        }
    }

    @Override
    public void modify(User user) throws SQLException {
        boolean hasNewPassword = (user.getPassword() != null && !user.getPassword().isEmpty());

        String sqlQuery;

        if (hasNewPassword) {
            sqlQuery = "UPDATE Users SET username = ?, password = ?, role = ? WHERE id = ?";
        } else  {
            sqlQuery = "UPDATE Users SET username = ?, role = ? WHERE id = ?";
        }

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, user.getUsername());

            if (hasNewPassword) {
                statement.setString(2, user.getPassword());
                statement.setString(3, user.getRole().name());
                statement.setString(4, user.getId());
            } else {
                statement.setString(2, user.getRole().name());
                statement.setString(3, user.getId());
            }

            statement.executeUpdate();
        }
    }

    @Override
    public void deleteById(String id) throws SQLException {
        String sqlQuery = "DELETE FROM Users WHERE id = ?";

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, id);
            statement.executeUpdate();
        }
    }
}
