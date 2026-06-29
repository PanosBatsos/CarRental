package com.example.carrental.model.repository;

import com.example.carrental.model.Role;
import com.example.carrental.model.User;

import java.sql.*;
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
}
