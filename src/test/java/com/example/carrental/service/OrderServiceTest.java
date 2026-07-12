package com.example.carrental.service;

import com.example.carrental.model.Order;
import com.example.carrental.model.repository.CarRepository;
import com.example.carrental.model.repository.DatabaseConnection;
import com.example.carrental.model.repository.OrderRepository;
import com.example.carrental.model.repository.RentalRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith({MockitoExtension.class})
public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private RentalRepository rentalRepository;

    @Mock
    private CarRepository carRepository;

    @Mock
    private DatabaseConnection databaseConnection;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(
                orderRepository, rentalRepository, carRepository, databaseConnection);
    }

    @Test
    void shouldReturnListOfOrders() throws SQLException {
        Order order1 = new Order();
        Order order2 = new Order();
        List<Order> expectedOrders = Arrays.asList(order1, order2);

        when(orderRepository.loadAllOrders()).thenReturn(expectedOrders);

        List<Order> actualOrders = orderService.loadAllOrders();

        assertEquals(expectedOrders, actualOrders, "The list of orders must be returned correctly by the repository");
        verify(orderRepository, times(1)).loadAllOrders();
    }

    @Test
    void shouldCallRepositoryApproveOrder() throws SQLException {
        String orderId = "test-order-uuid";
        String carId = "test-car-uuid";

        orderService.approveOrder(orderId, carId);

        verify(orderRepository, times(1)).approveOrder(orderId, carId);
    }

    @Test
    void shouldCallRepositoryRejectOrder() throws SQLException {
        String orderId = "test-order-uuid";

        orderService.rejectOrder(orderId);

        verify(orderRepository, times(1)).rejectOrder(orderId);
    }

    @Test
    void shouldCallRepositoryModify() throws SQLException {
        Order orderToModify = new Order();

        orderService.modifyOrder(orderToModify);

        verify(orderRepository, times(1)).modifyOrder(orderToModify);
    }

    @Test
    void shouldCallRepositoryDeleteOrder() throws SQLException {
        String orderId = "test-order-uuid";

        orderService.deleteOrder(orderId);

        verify(orderRepository, times(1)).deleteOrder(orderId);
    }
}
