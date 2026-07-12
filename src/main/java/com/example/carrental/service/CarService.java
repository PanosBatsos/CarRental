package com.example.carrental.service;

import com.example.carrental.model.Car;
import com.example.carrental.model.repository.CarRepository;
import com.example.carrental.model.repository.CarRepositoryImpl;

import java.sql.SQLException;
import java.util.List;

public class CarService {
    private final CarRepository carRepository;

    public CarService() throws SQLException {
        this.carRepository = new CarRepositoryImpl();
    }

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public List<Car> loadAllCars() throws SQLException{
        return carRepository.loadAllCars();
    }

    public void create(Car car) throws SQLException{
        carRepository.create(car);
    }

    public void modify(Car car, String licencePlate) throws SQLException {
        carRepository.modify(car, licencePlate);
    }

    public void deleteById(String id) throws SQLException {
        carRepository.deleteById(id);
    }
}
