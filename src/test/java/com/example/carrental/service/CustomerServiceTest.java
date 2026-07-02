package com.example.carrental.service;


import com.example.carrental.model.Customer;
import com.example.carrental.model.repository.CustomerRepository;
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
public class CustomerServiceTest {
    @Mock
    private CustomerRepository customerRepository;

    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        customerService = new CustomerService(customerRepository);
    }

    @Test
    void shouldReturnListOfCustomers() throws SQLException {
        Customer customer1 = new Customer();
        Customer customer2 = new Customer();
        List<Customer> expectedCustomers = Arrays.asList(customer1, customer2);
        when(customerRepository.loadAllCustomers()).thenReturn(expectedCustomers);
        List<Customer> actualCustomers = customerService.loadAllCustomers();
        assertEquals(expectedCustomers, actualCustomers, "The list of customers must be returned correctly by the repository");
        verify(customerRepository, times(1)).loadAllCustomers();
    }

    @Test
    void shouldCallRepositoryCreate() throws SQLException {
        Customer newCustomer = new Customer();
        customerService.create(newCustomer);
        verify(customerRepository, times(1)).create(newCustomer);
    }

    @Test
    void shouldCallRepositoryModify() throws SQLException {
        Customer customerToModify = new Customer();
        customerService.modify(customerToModify);
        verify(customerRepository, times(1)).modify(customerToModify);
    }

    @Test
    void shouldCallRepositoryDeleteById() throws SQLException {
        String customerId = "some-uuid-string";
        customerService.deleteById(customerId);
        verify(customerRepository, times(1)).deleteById(customerId);
    }
}
