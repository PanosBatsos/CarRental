package com.example.carrental.model.repository;

import com.example.carrental.model.Order;

import java.sql.SQLException;
import java.util.List;

public interface OrderRepository {
    public List<Order> loadAllOrders() throws SQLException;
    public void approveOrder(String id, String carId) throws SQLException;
    public void rejectOrder(String id) throws SQLException;
    public void modifyOrder(Order order) throws SQLException;
    public void deleteOrder(String id) throws SQLException;
}
