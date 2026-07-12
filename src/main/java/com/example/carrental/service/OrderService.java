package com.example.carrental.service;

import com.example.carrental.model.Order;
import com.example.carrental.model.repository.OrderRepository;
import com.example.carrental.model.repository.OrderRepositoryImpl;

import java.sql.SQLException;
import java.util.List;

public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService() throws SQLException {
        this.orderRepository = new OrderRepositoryImpl();
    }

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> loadAllOrders() throws SQLException {
        return orderRepository.loadAllOrders();
    }

    public void approveOrder(String id, String carId) throws SQLException {
        orderRepository.approveOrder(id, carId);
    }

    public void rejectOrder(String id) throws SQLException {
        orderRepository.rejectOrder(id);
    }

    public void modifyOrder(Order order) throws SQLException {
        orderRepository.modifyOrder(order);
    }

    public void deleteOrder(String id) throws SQLException {
        orderRepository.deleteOrder(id);
    }
}
