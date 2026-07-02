package com.example.carrental.controller;

import com.example.carrental.model.Customer;
import com.example.carrental.service.CustomerService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.List;

public class CustomersViewController {
    @FXML
    private TableView<Customer> customersTableView;

    @FXML
    private TableColumn<Customer, String> idColumn;

    @FXML
    private TableColumn<Customer, String> firstnameColumn;

    @FXML
    private TableColumn<Customer, String> lastnameColumn;

    @FXML
    private TableColumn<Customer, String> vatNumberColumn;

    @FXML
    private TableColumn<Customer, String> identityNumberColumn;

    @FXML
    private TableColumn<Customer, String> phoneNumberColumn;

    @FXML
    private TextField firstnameTextField;

    @FXML
    private TextField lastnameTextField;

    @FXML
    private TextField vatNumberTextField;

    @FXML
    private TextField idNumberTextField;

    @FXML
    private TextField phoneNumberTextField;

    @FXML
    private Button createButton;

    @FXML
    private Button modifyButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Label messageLabel;

    private final CustomerService customerService;


    public CustomersViewController() throws SQLException {
        this.customerService = new CustomerService();
    }

    @FXML
    public void initialize() throws SQLException {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        firstnameColumn.setCellValueFactory(new PropertyValueFactory<>("firstname"));
        lastnameColumn.setCellValueFactory(new PropertyValueFactory<>("lastname"));
        vatNumberColumn.setCellValueFactory(new PropertyValueFactory<>("vatNumber"));
        identityNumberColumn.setCellValueFactory(new PropertyValueFactory<>("idNumber"));
        phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));

        customersTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                fillForm(newValue);
                messageLabel.setText("Customer selected: " + newValue.getFirstname() + " " + newValue.getLastname());
            }
        });

        loadCustomersToTable();
    }


    public void createCustomer() {
        Customer customer = getTextFields();

        try {
            customerService.create(customer);

            clearTextFields();
            loadCustomersToTable();

            messageLabel.setText("Customer " + customer.getFirstname() + " " + customer.getLastname() + " created successfully!");
        } catch (SQLException e) {
            messageLabel.setText("Error: VAT or ID Number already exists!");
        }
    }


    public void modifyCustomer() {
        Customer customer = customersTableView.getSelectionModel().getSelectedItem();

        if (customer == null) {
            messageLabel.setText("Please select a customer from the table!");
            return;
        }


        customer.setFirstname(firstnameTextField.getText().trim());
        customer.setLastname(lastnameTextField.getText().trim());
        customer.setVatNumber(vatNumberTextField.getText().trim());
        customer.setIdNumber(idNumberTextField.getText().trim());
        customer.setPhoneNumber(phoneNumberTextField.getText().trim());

        try {

            customerService.modify(customer);

            clearTextFields();
            loadCustomersToTable();

            messageLabel.setText("Customer modified successfully!");

        } catch (SQLException e) {
            messageLabel.setText("Error updating customer! Check if new VAT/ID is already in use.");
        }
    }


    public void deleteCustomer() {
        Customer customer = customersTableView.getSelectionModel().getSelectedItem();

        if (customer == null) {
            messageLabel.setText("You didn't select a customer to delete!");
            return;
        }

        try {
            customerService.deleteById(customer.getId());

            clearTextFields();
            loadCustomersToTable();

            messageLabel.setText("Customer deleted successfully!");
        } catch (SQLException e) {
            messageLabel.setText("Error: Cannot delete customer! They might have active rentals.");

        }
    }


    private void loadCustomersToTable() throws SQLException {
        List<Customer> customers = customerService.loadAllCustomers();

        customersTableView.getItems().clear();
        customersTableView.getItems().addAll(customers);
        customersTableView.refresh();
    }

    private Customer getTextFields() {
        Customer customer = new Customer();
        customer.setFirstname(firstnameTextField.getText().trim());
        customer.setLastname(lastnameTextField.getText().trim());
        customer.setVatNumber(vatNumberTextField.getText().trim());
        customer.setIdNumber(idNumberTextField.getText().trim());
        customer.setPhoneNumber(phoneNumberTextField.getText().trim());
        return customer;
    }

    private void fillForm(Customer customer) {
        firstnameTextField.setText(customer.getFirstname());
        lastnameTextField.setText(customer.getLastname());
        vatNumberTextField.setText(customer.getVatNumber());
        idNumberTextField.setText(customer.getIdNumber());
        phoneNumberTextField.setText(customer.getPhoneNumber());
    }

    private void clearTextFields() {
        firstnameTextField.clear();
        lastnameTextField.clear();
        vatNumberTextField.clear();
        idNumberTextField.clear();
        phoneNumberTextField.clear();
    }
}
