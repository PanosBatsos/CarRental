package com.example.carrental.service;

import com.example.carrental.model.Customer;
import com.example.carrental.model.repository.CustomerRepository;
import com.example.carrental.model.repository.CustomerRepositoryImpl;

import java.sql.SQLException;
import java.util.List;

public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService() throws SQLException {
        this.customerRepository = new CustomerRepositoryImpl();
    }

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> loadAllCustomers() throws SQLException{
        return customerRepository.loadAllCustomers();
    }

    public void create(Customer customer) throws SQLException {
        customerRepository.create(customer);
    }

    public void modify(Customer customer) throws SQLException {
        customerRepository.modify(customer);
    }

    public void deleteById(String id) throws SQLException {
        customerRepository.deleteById(id);
    }
}
