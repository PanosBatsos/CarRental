package com.example.carrental.model.repository;

import com.example.carrental.model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepositoryImpl implements CustomerRepository{
    private final DatabaseConnection databaseConnection;

    public CustomerRepositoryImpl() throws SQLException {
        this.databaseConnection = DatabaseConnection.getInstance();
    }

    @Override
    public List<Customer> loadAllCustomers() throws SQLException {
        String sqlQuery = "SELECT * FROM Customers";
        List<Customer> customers = new ArrayList<>();

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Customer customer = new Customer();
                customer.setId(resultSet.getString("id"));
                customer.setFirstname(resultSet.getString("firstname"));
                customer.setLastname(resultSet.getString("lastname"));
                customer.setVatNumber(resultSet.getString("vat_number"));
                customer.setIdNumber(resultSet.getString("id_number"));
                customer.setPhoneNumber(resultSet.getString("phone_number"));
                customers.add(customer);
            }
        }
        return customers;
    }

    @Override
    public void create(Customer customer) throws SQLException {
        String sqlQuery = "INSERT INTO Customers(id, firstname, lastname, vat_number, id_number, phone_number) " +
                "VALUES (UUID(), ?, ?, ?, ?, ?)";

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, customer.getFirstname());
            statement.setString(2, customer.getLastname());
            statement.setString(3, customer.getVatNumber());
            statement.setString(4, customer.getIdNumber());
            statement.setString(5, customer.getPhoneNumber());

            statement.executeUpdate();
        }
    }

    @Override
    public void modify(Customer customer) throws SQLException {
        String sqlQuery = "UPDATE Customers SET firstname = ?, lastname = ?, vat_number = ?, id_number = ?, phone_number = ? WHERE id = ?";

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, customer.getFirstname());
            statement.setString(2, customer.getLastname());
            statement.setString(3, customer.getVatNumber());
            statement.setString(4, customer.getIdNumber());
            statement.setString(5, customer.getPhoneNumber());
            statement.setString(6, customer.getId());

            statement.executeUpdate();
        }
    }

    @Override
    public void deleteById(String id) throws SQLException {
        String sqlQuery = "DELETE FROM Customers WHERE id = ?";

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, id);

            statement.executeUpdate();
        }
    }


}
