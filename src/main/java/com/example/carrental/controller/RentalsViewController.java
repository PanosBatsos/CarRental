package com.example.carrental.controller;

import com.example.carrental.model.Rental;
import com.example.carrental.service.RentalService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class RentalsViewController {

    @FXML
    private TableView<Rental> rentalsTableView;

    @FXML
    private TableColumn<Rental, String> idColumn;

    @FXML
    private TableColumn<Rental, String> customerIdColumn;

    @FXML
    private TableColumn<Rental, String> carIdColumn;

    @FXML
    private TableColumn<Rental, String> orderIdColumn;

    @FXML
    private TableColumn<Rental, LocalDate> startDateColumn;

    @FXML
    private TableColumn<Rental, LocalDate> endDateColumn;

    @FXML
    private TableColumn<Rental, Double> totalCostColumn;

    @FXML
    private TextField customerIdTextField;

    @FXML
    private TextField carIdTextField;

    @FXML
    private TextField orderIdTextField;

    @FXML
    private DatePicker startDatePicker;

    @FXML
    private DatePicker endDatePicker;

    @FXML
    private TextField totalCostTextField;

    @FXML
    private Button createButton;

    @FXML
    private Button modifyButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Label messageLabel;

    private final RentalService rentalService;

    public RentalsViewController() throws SQLException {
        this.rentalService = new RentalService();
    }

    @FXML
    public void initialize() throws SQLException {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        carIdColumn.setCellValueFactory(new PropertyValueFactory<>("carId"));
        orderIdColumn.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        startDateColumn.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        endDateColumn.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        totalCostColumn.setCellValueFactory(new PropertyValueFactory<>("totalCost"));

        rentalsTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                fillForm(newValue);
                messageLabel.setText("Rental selected: " + newValue.getId());
            }
        });

        loadRentalsToTable();
    }

    @FXML
    public void createRental() {
        try {
            Rental rental = getFieldsFromForm();
            // Δημιουργία νέου UUID για τη νέα εγγραφή
            rental.setId(UUID.randomUUID().toString());

            rentalService.create(rental);

            clearForm();
            loadRentalsToTable();

            messageLabel.setText("Rental created successfully!");
        } catch (NumberFormatException e) {
            messageLabel.setText("Error: Total Cost must be a valid number!");
        } catch (SQLException e) {
            messageLabel.setText("Database Error: Check if Customer/Car/Order IDs exist.");
        }
    }

    @FXML
    public void modifyRental() {
        Rental rental = rentalsTableView.getSelectionModel().getSelectedItem();

        if (rental == null) {
            messageLabel.setText("Please select a rental from the table!");
            return;
        }

        try {
            rental.setCustomerId(customerIdTextField.getText().trim());
            rental.setCarId(carIdTextField.getText().trim());
            rental.setOrderId(orderIdTextField.getText().trim());
            rental.setStartDate(startDatePicker.getValue());
            rental.setEndDate(endDatePicker.getValue());
            rental.setTotalCost(Double.parseDouble(totalCostTextField.getText().trim()));

            rentalService.modify(rental);

            clearForm();
            loadRentalsToTable();

            messageLabel.setText("Rental modified successfully!");
        } catch (NumberFormatException e) {
            messageLabel.setText("Error: Total Cost must be a valid number!");
        } catch (SQLException e) {
            messageLabel.setText("Database Error: Check your foreign keys.");
        }
    }

    @FXML
    public void deleteRental() {
        Rental rental = rentalsTableView.getSelectionModel().getSelectedItem();

        if (rental == null) {
            messageLabel.setText("You didn't select a rental to delete!");
            return;
        }

        try {
            rentalService.deleteById(rental.getId());

            clearForm();
            loadRentalsToTable();

            messageLabel.setText("Rental deleted successfully!");
        } catch (SQLException e) {
            messageLabel.setText("Error: Cannot delete this rental right now.");
        }
    }

    private void loadRentalsToTable() throws SQLException {
        List<Rental> rentals = rentalService.loadAllRentals();

        rentalsTableView.getItems().clear();
        rentalsTableView.getItems().addAll(rentals);
        rentalsTableView.refresh();
    }

    private Rental getFieldsFromForm() throws NumberFormatException {
        Rental rental = new Rental();
        rental.setCustomerId(customerIdTextField.getText().trim());
        rental.setCarId(carIdTextField.getText().trim());
        rental.setOrderId(orderIdTextField.getText().trim());
        rental.setStartDate(startDatePicker.getValue());
        rental.setEndDate(endDatePicker.getValue());
        rental.setTotalCost(Double.parseDouble(totalCostTextField.getText().trim()));
        return rental;
    }

    private void fillForm(Rental rental) {
        customerIdTextField.setText(rental.getCustomerId());
        carIdTextField.setText(rental.getCarId());
        orderIdTextField.setText(rental.getOrderId());
        startDatePicker.setValue(rental.getStartDate());
        endDatePicker.setValue(rental.getEndDate());
        totalCostTextField.setText(String.valueOf(rental.getTotalCost()));
    }

    private void clearForm() {
        customerIdTextField.clear();
        carIdTextField.clear();
        orderIdTextField.clear();
        startDatePicker.setValue(null);
        endDatePicker.setValue(null);
        totalCostTextField.clear();
    }
}