package com.example.carrental.model.repository;


import com.example.carrental.model.Rental;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RentalRepositoryImpl implements RentalRepository {

    private final DatabaseConnection databaseConnection;

    public RentalRepositoryImpl() throws SQLException {
        this.databaseConnection = DatabaseConnection.getInstance();
    }

    @Override
    public List<Rental> loadAllRentals() throws SQLException {
        String sqlQuery = "SELECT * FROM Rentals";
        List<Rental> rentals = new ArrayList<>();
        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Rental rental = new Rental();
                rental.setId(resultSet.getString("id"));
                rental.setCustomerId(resultSet.getString("customer_id"));
                rental.setCarId(resultSet.getString("car_id"));
                rental.setOrderId(resultSet.getString("order_id"));
                rental.setStartDate(resultSet.getDate("start_date").toLocalDate());
                rental.setEndDate(resultSet.getDate("end_date").toLocalDate());
                rental.setTotalCost(resultSet.getDouble("total_cost"));
                rentals.add(rental);
            }
        }
        return rentals;
    }

    @Override
    public void create(Rental rental) throws SQLException {
        String sqlQuery = "INSERT INTO Rentals (id, customer_id, car_id, order_id, start_date, end_date, total_cost) VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, rental.getId());
            statement.setString(2, rental.getCustomerId());
            statement.setString(3, rental.getCarId());
            statement.setString(4, rental.getOrderId());
            statement.setDate(5, java.sql.Date.valueOf(rental.getStartDate()));
            statement.setDate(6, java.sql.Date.valueOf(rental.getEndDate()));
            statement.setDouble(7, rental.getTotalCost());
            statement.executeUpdate();
        }
    }

    @Override
    public void modify(Rental rental) throws SQLException {
        String sqlQuery = "UPDATE Rentals SET customer_id = ?, car_id = ?, order_id = ?, start_date = ?, end_date = ?, total_cost = ? WHERE id = ?";
        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, rental.getCustomerId());
            statement.setString(2, rental.getCarId());
            statement.setString(3, rental.getOrderId());
            statement.setDate(4, java.sql.Date.valueOf(rental.getStartDate()));
            statement.setDate(5, java.sql.Date.valueOf(rental.getEndDate()));
            statement.setDouble(6, rental.getTotalCost());
            statement.setString(7, rental.getId());
            statement.executeUpdate();
        }
    }

    @Override
    public void deleteById(String id) throws SQLException {
        String sqlQuery = "DELETE FROM Rentals WHERE id = ?";
        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, id);
            statement.executeUpdate();
        }
    }
}
