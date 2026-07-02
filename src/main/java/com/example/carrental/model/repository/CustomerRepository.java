package com.example.carrental.model.repository;

import com.example.carrental.model.Customer;

import java.sql.SQLException;
import java.util.List;

public interface CustomerRepository {
    public List<Customer> loadAllCustomers() throws SQLException;
    public void create(Customer customer) throws SQLException;
    public void modify(Customer customer) throws SQLException;
    public void deleteById(String id) throws SQLException;
}
