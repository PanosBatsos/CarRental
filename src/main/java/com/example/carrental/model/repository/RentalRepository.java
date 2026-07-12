package com.example.carrental.model.repository;

import com.example.carrental.model.Rental;

import java.sql.SQLException;
import java.util.List;

public interface RentalRepository {
    List<Rental> loadAllRentals() throws SQLException;
    void create(Rental rental) throws SQLException;
    void modify(Rental rental) throws SQLException;
    void deleteById(String id) throws SQLException;
}
