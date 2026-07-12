package com.example.carrental.service;

import com.example.carrental.model.CarStatus;
import com.example.carrental.model.Order;
import com.example.carrental.model.OrderStatus;
import com.example.carrental.model.Rental;
import com.example.carrental.model.repository.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

public class OrderService {
    private final OrderRepository orderRepository;
    private final RentalRepository rentalRepository;
    private final CarRepository carRepository;
    private final DatabaseConnection databaseConnection;

    public OrderService() throws SQLException {
        this.rentalRepository = new RentalRepositoryImpl();
        this.carRepository = new CarRepositoryImpl();
        this.databaseConnection = DatabaseConnection.getInstance();
        this.orderRepository = new OrderRepositoryImpl();
    }

    public OrderService(OrderRepository orderRepository, RentalRepository rentalRepository, CarRepository carRepository, DatabaseConnection databaseConnection) {
        this.orderRepository = orderRepository;
        this.rentalRepository = rentalRepository;
        this.carRepository = carRepository;
        this.databaseConnection = databaseConnection;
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

    public Rental approveOrderAndCreateRental(Order order, String carId) throws SQLException {
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalStateException(
                    "Only PENDING orders can be approved (current: " + order.getStatus() + ").");
        }
        if (order.getStartDate() == null || order.getEndDate() == null
                || order.getEndDate().isBefore(order.getStartDate())) {
            throw new IllegalArgumentException("Invalid rental dates.");
        }

        long days = ChronoUnit.DAYS.between(order.getStartDate(), order.getEndDate());
        if (days <= 0) days = 1; // ίδια μέρα => 1 ημέρα χρέωσης (business decision)
        double totalCost = days * dailyRateFor(order.getRequestedCategory());

        Rental rental = new Rental();
        rental.setId(UUID.randomUUID().toString());
        rental.setOrderId(order.getId());
        rental.setCustomerId(order.getCustomerId());
        rental.setCarId(carId);
        rental.setStartDate(order.getStartDate());
        rental.setEndDate(order.getEndDate());
        rental.setTotalCost(totalCost);

        Connection connection = databaseConnection.getConnection();
        boolean previousAutoCommit = connection.getAutoCommit();
        try {
            connection.setAutoCommit(false);

            orderRepository.approveOrder(order.getId(), carId);
            carRepository.updateStatus(carId, CarStatus.RENTED);
            rentalRepository.create(rental);

            connection.commit();
            return rental;
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(previousAutoCommit);
        }
    }

    private double dailyRateFor(String category) {
        if (category == null) return 40.0;
        switch (category.trim().toUpperCase()) {
            case "ECONOMY": return 30.0;
            case "COMPACT": return 40.0;
            case "SUV":     return 65.0;
            case "LUXURY":  return 120.0;
            default:        return 40.0;
        }
    }
}
