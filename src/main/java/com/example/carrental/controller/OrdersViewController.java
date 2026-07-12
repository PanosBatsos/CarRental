package com.example.carrental.controller;

import com.example.carrental.model.Car;
import com.example.carrental.model.Order;
import com.example.carrental.model.OrderStatus;
import com.example.carrental.model.Rental;
import com.example.carrental.service.CarService;
import com.example.carrental.service.OrderService;
import com.example.carrental.service.RentalService;
import com.mysql.cj.jdbc.result.CachedResultSetMetaData;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;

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
    private ComboBox<Car> carComboBox;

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
    private final CarService carService;
    public OrdersViewController() throws SQLException {
        this.orderService = new OrderService();
        this.carService = new CarService();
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

        List<Car> availableCars = carService.getAvailableCars();
        carComboBox.setItems(FXCollections.observableArrayList(availableCars));

        carComboBox.setConverter(new StringConverter<Car>() {
            @Override
            public String toString(Car car) {
                if (car == null) return "";
                return car.getBrand() + " " + car.getModel() + " (" + car.getLicencePlate() + ")";
            }

            @Override
            public Car fromString(String string) {
                return null;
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
        if (order.getStatus() != OrderStatus.PENDING) {
            messageLabel.setText("Only pending orders can be approved!");
            return;
        }

        Car selectedCar = carComboBox.getValue();
        if (selectedCar == null) {
            messageLabel.setText("Please select a car from the dropdown to assign!");
            return;
        }

        try {
            Rental rental = orderService.approveOrderAndCreateRental(order, selectedCar.getId());


            carComboBox.setItems(FXCollections.observableArrayList(carService.getAvailableCars()));

            clearForm();
            loadOrdersToTable();
            messageLabel.setText("Order approved! Rental created — total cost: " + rental.getTotalCost() + "€");
        } catch (IllegalStateException | IllegalArgumentException e) {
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

        Car selectedCar = carComboBox.getValue();
        order.setCarId(selectedCar != null ? String.valueOf(selectedCar.getId()) : null);

        order.setStartDate(startDatePicker.getValue());
        order.setEndDate(endDatePicker.getValue());

        try {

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

        String orderCarId = order.getCarId();
        if (orderCarId != null && !orderCarId.isEmpty()) {
            Car match = null;
            for (Car car : carComboBox.getItems()) {
                if (orderCarId.equals(car.getId())) { match = car; break; }
            }
            if (match == null) {
                try {
                    carService.findById(orderCarId).ifPresent(c -> {
                        carComboBox.getItems().add(c);
                        carComboBox.getSelectionModel().select(c);
                    });
                } catch (SQLException e) {
                    messageLabel.setText("Could not load assigned car.");
                }
            } else {
                carComboBox.getSelectionModel().select(match);
            }
        } else {
            carComboBox.getSelectionModel().clearSelection();
        }

        startDatePicker.setValue(order.getStartDate());
        endDatePicker.setValue(order.getEndDate());

    }

    private void clearForm() {
        customerIdTextField.clear();
        categoryTextField.clear();
        carComboBox.getSelectionModel().clearSelection();
        startDatePicker.setValue(null);
        endDatePicker.setValue(null);
    }
}
