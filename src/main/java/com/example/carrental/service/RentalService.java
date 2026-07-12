package com.example.carrental.service;

import com.example.carrental.model.Rental;
import com.example.carrental.model.repository.RentalRepository;
import com.example.carrental.model.repository.RentalRepositoryImpl;

import java.sql.SQLException;
import java.util.List;

public class RentalService {

    private final RentalRepository rentalRepository;

    public RentalService() throws SQLException {
        this.rentalRepository = new RentalRepositoryImpl();
    }

    public RentalService(RentalRepository rentalRepository) {
        this.rentalRepository = rentalRepository;
    }

    public List<Rental> loadAllRentals() throws SQLException {
        return rentalRepository.loadAllRentals();
    }

    public void create(Rental rental) throws SQLException {
        rentalRepository.create(rental);
    }

    public void modify(Rental rental) throws SQLException {
        rentalRepository.modify(rental);
    }

    public void deleteById(String id) throws SQLException {
        rentalRepository.deleteById(id);
    }
}
