package com.example.carrental.controller;

import com.example.carrental.model.Order;
import com.example.carrental.model.OrderStatus;
import com.example.carrental.service.OrderService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class OrdersViewController {

    @FXML
    private TableView<Order> ordersTableView;

    @FXML
    private TableColumn<Order, String> idColumn;

    @FXML
    private TableColumn<Order, String> customerIdColumn;

    @FXML
    private TableColumn<Order, String> carIdColumn;

    @FXML
    private TableColumn<Order, String> categoryColumn;

    @FXML
    private TableColumn<Order, LocalDate> startDateColumn;

    @FXML
    private TableColumn<Order, LocalDate> endDateColumn;

    @FXML
    private TableColumn<Order, OrderStatus> statusColumn;

    @FXML
    private TextField customerIdTextField;

    @FXML
    private TextField categoryTextField;

    @FXML
    private DatePicker startDatePicker;

    @FXML
    private DatePicker endDatePicker;

    @FXML
    private TextField carIdTextField;

    @FXML
    private TextField statusTextField;

    @FXML
    private Button approveButton;

    @FXML
    private Button rejectButton;

    @FXML
    private Button modifyButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Label messageLabel;

    private final OrderService orderService;

    public OrdersViewController() throws SQLException {
        this.orderService = new OrderService();
    }

    @FXML
    public void initialize() throws SQLException {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        carIdColumn.setCellValueFactory(new PropertyValueFactory<>("carId"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("requestedCategory"));
        startDateColumn.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        endDateColumn.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        ordersTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                fillForm(newValue);
                messageLabel.setText("Order selected: " + newValue.getId());
            }
        });

        loadOrdersToTable();
    }

    @FXML
    public void approveOrder() {
        Order order = ordersTableView.getSelectionModel().getSelectedItem();

        if (order == null) {
            messageLabel.setText("Please select a pending order from the table!");
            return;
        }

        String carId = carIdTextField.getText().trim();

        try {
            orderService.approveOrder(order.getId(), carId);

            clearForm();
            loadOrdersToTable();

            messageLabel.setText("Order approved successfully! Car assigned.");
        } catch (IllegalArgumentException e) {
            messageLabel.setText("Validation Error: " + e.getMessage());
        } catch (SQLException e) {
            messageLabel.setText("Database Error: Could not approve the order.");
        }
    }

    @FXML
    public void rejectOrder() {
        Order order = ordersTableView.getSelectionModel().getSelectedItem();

        if (order == null) {
            messageLabel.setText("Please select a pending order from the table!");
            return;
        }

        try {
            orderService.rejectOrder(order.getId());

            clearForm();
            loadOrdersToTable();

            messageLabel.setText("Order rejected successfully.");
        } catch (SQLException e) {
            messageLabel.setText("Database Error: Could not reject the order.");
        }
    }

    @FXML
    public void modifyOrder() {
        Order order = ordersTableView.getSelectionModel().getSelectedItem();

        if (order == null) {
            messageLabel.setText("Please select an order from the table to modify!");
            return;
        }


        order.setCustomerId(customerIdTextField.getText().trim());
        order.setRequestedCategory(categoryTextField.getText().trim());

        String carIdInput = carIdTextField.getText().trim();
        order.setCarId(carIdInput.isEmpty() ? null : carIdInput);

        order.setStartDate(startDatePicker.getValue());
        order.setEndDate(endDatePicker.getValue());

        try {
            order.setStatus(OrderStatus.valueOf(statusTextField.getText().trim().toUpperCase()));

            orderService.modifyOrder(order);

            clearForm();
            loadOrdersToTable();

            messageLabel.setText("Order modified successfully!");
        } catch (IllegalArgumentException e) {
            messageLabel.setText("Validation Error: " + e.getMessage());
        } catch (SQLException e) {
            messageLabel.setText("Database Error: Check if Customer/Car ID exists.");
        }
    }

    @FXML
    public void deleteOrder() {
        Order order = ordersTableView.getSelectionModel().getSelectedItem();

        if (order == null) {
            messageLabel.setText("You didn't select an order to delete!");
            return;
        }

        try {
            orderService.deleteOrder(order.getId());

            clearForm();
            loadOrdersToTable();

            messageLabel.setText("Order deleted successfully!");
        } catch (SQLException e) {
            messageLabel.setText("Error: Cannot delete this order right now.");
        }
    }


    private void loadOrdersToTable() throws SQLException {
        List<Order> orders = orderService.loadAllOrders();

        ordersTableView.getItems().clear();
        ordersTableView.getItems().addAll(orders);
        ordersTableView.refresh();
    }

    private void fillForm(Order order) {
        customerIdTextField.setText(order.getCustomerId());
        categoryTextField.setText(order.getRequestedCategory());

        carIdTextField.setText(order.getCarId() != null ? order.getCarId() : "");

        startDatePicker.setValue(order.getStartDate());
        endDatePicker.setValue(order.getEndDate());

        statusTextField.setText(order.getStatus().name());
    }

    private void clearForm() {
        customerIdTextField.clear();
        categoryTextField.clear();
        carIdTextField.clear();
        statusTextField.clear();


        startDatePicker.setValue(null);
        endDatePicker.setValue(null);
    }
}
