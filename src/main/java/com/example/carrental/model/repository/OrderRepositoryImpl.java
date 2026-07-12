package com.example.carrental.model.repository;

import com.example.carrental.model.Car;
import com.example.carrental.model.Order;
import com.example.carrental.model.OrderStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderRepositoryImpl implements OrderRepository{
    private final DatabaseConnection databaseConnection;

    public OrderRepositoryImpl() throws SQLException {
        this.databaseConnection = DatabaseConnection.getInstance();
    }

    @Override
    public List<Order> loadAllOrders() throws SQLException {
        String sqlQuery = "SELECT * FROM Orders";

        List<Order> orders = new ArrayList<>();
        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Order order = new Order();
                order.setId(resultSet.getString("id"));
                order.setCustomerId(resultSet.getString("customer_id"));
                order.setCarId(resultSet.getString("car_id"));
                order.setRequestedCategory(resultSet.getString("requested_category"));
                order.setStartDate(resultSet.getDate("start_date").toLocalDate());
                order.setEndDate(resultSet.getDate("end_date").toLocalDate());
                order.setStatus(OrderStatus.valueOf(resultSet.getString("status")));
                orders.add(order);
            }
        }
        return orders;
    }

    @Override
    public void approveOrder(String id, String carId) throws SQLException {
        String sqlQuery = "UPDATE Orders SET status = 'APPROVED', car_id = ? WHERE id = ?";

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)){
            statement.setString(1, carId);
            statement.setString(2, id);
            statement.executeUpdate();
        }
    }

    @Override
    public void rejectOrder(String id) throws SQLException {
        String sqlQuery = "UPDATE Orders SET status = 'REJECTED' WHERE id = ?";

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, id);
            statement.executeUpdate();
        }
    }

    @Override
    public void modifyOrder(Order order) throws SQLException {
        String sqlQuery = "UPDATE Orders SET customer_id = ?, car_id = ?, requested_category = ?, start_date = ?, end_date = ?, status = ? WHERE id = ?";

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, order.getCustomerId());
            statement.setString(2, order.getCarId());
            statement.setString(3, order.getRequestedCategory());
            statement.setDate(4, java.sql.Date.valueOf(order.getStartDate()));
            statement.setDate(5, java.sql.Date.valueOf(order.getEndDate()));
            statement.setString(6, order.getStatus().toString());
            statement.setString(7, order.getId());
            statement.executeUpdate();
        }
    }

    @Override
    public void deleteOrder(String id) throws SQLException {
        String sqlQuery = "DELETE FROM Orders WHERE id = ?";

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, id);
            statement.executeUpdate();
        }
    }


}
