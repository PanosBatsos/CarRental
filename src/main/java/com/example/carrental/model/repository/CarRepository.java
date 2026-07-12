package com.example.carrental.model.repository;

import com.example.carrental.model.Car;
import com.example.carrental.model.CarStatus;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CarRepository {
    public List<Car> loadAllCars() throws SQLException;
    public void create(Car car) throws SQLException;
    public void modify(Car car, String licencePlate) throws SQLException;
    public void deleteById(String id) throws SQLException;
    public List<Car> getAvailableCars() throws SQLException;
    void updateStatus(String id, CarStatus status) throws SQLException;
    Optional<Car> findById(String id) throws SQLException;
}
