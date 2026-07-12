package com.example.carrental.model.repository;

import com.example.carrental.model.Car;
import com.example.carrental.model.CarStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CarRepositoryImpl implements CarRepository{

    private final DatabaseConnection databaseConnection;

    public CarRepositoryImpl() throws SQLException {
        this.databaseConnection = DatabaseConnection.getInstance();
    }

    @Override
    public List<Car> loadAllCars() throws SQLException {
        List<Car> cars = new ArrayList<>();
        String sqlQuery = "SELECT * FROM Cars";

        Connection connection = databaseConnection.getConnection();


        try (PreparedStatement statement = connection.prepareStatement(sqlQuery);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Car car = new Car();
                car.setId(resultSet.getString("id"));
                car.setLicencePlate(resultSet.getString("licence_plate"));
                car.setBrand(resultSet.getString("brand"));
                car.setModel(resultSet.getString("model"));
                car.setCategory(resultSet.getString("category"));
                car.setStatus(CarStatus.valueOf(resultSet.getString("status")));
                cars.add(car);
            }
        }
        return cars;
    }

    @Override
    public void create(Car car) throws SQLException {
        String sqlQuery = "INSERT INTO Cars (id, licence_plate, brand, model, category, status) " +
                "VALUES (UUID(), ?, ?, ?, ?, ?)";

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, car.getLicencePlate());
            statement.setString(2, car.getBrand());
            statement.setString(3, car.getModel());
            statement.setString(4, car.getCategory());
            statement.setString(5, car.getStatus().name());

            statement.executeUpdate();
        }
    }

    @Override
    public void modify(Car car, String licencePlate) throws SQLException {
        String sqlQuery;
        boolean samePlate = true;
        if (!licencePlate.equals(car.getLicencePlate())) {
            sqlQuery = "UPDATE Cars SET licence_plate = ?, brand = ?, model = ?, category = ?, status = ? WHERE id = ?";
            samePlate = false;
        } else {
            sqlQuery = "UPDATE Cars SET brand = ?, model = ?, category = ?, status = ? WHERE id = ?";
        }

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            if (samePlate) {
                statement.setString(1, car.getBrand());
                statement.setString(2, car.getModel());
                statement.setString(3, car.getCategory());
                statement.setString(4, car.getStatus().name());
                statement.setString(5, car.getId());
            } else {
                statement.setString(1, car.getLicencePlate());
                statement.setString(2, car.getBrand());
                statement.setString(3, car.getModel());
                statement.setString(4, car.getCategory());
                statement.setString(5, car.getStatus().name());
                statement.setString(6, car.getId());
            }

            statement.executeUpdate();
        }
    }

    @Override
    public void deleteById(String id) throws SQLException {
        String sqlQuery = "DELETE FROM Cars WHERE id = ?";

        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, id);
            statement.executeUpdate();
        }
    }

    @Override
    public List<Car> getAvailableCars() throws SQLException {
        List<Car> availableCars = new ArrayList<>();
        String sqlQuery = "SELECT * FROM Cars WHERE status = 'AVAILABLE'";
        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Car car = new Car();
                car.setId(resultSet.getString("id"));
                car.setLicencePlate(resultSet.getString("licence_plate"));
                car.setBrand(resultSet.getString("brand"));
                car.setModel(resultSet.getString("model"));
                car.setCategory(resultSet.getString("category"));
                car.setStatus(CarStatus.valueOf(resultSet.getString("status")));
                availableCars.add(car);
            }
        }
        return availableCars;
    }

    @Override
    public void updateStatus(String id, CarStatus status) throws SQLException {
        String sqlQuery = "UPDATE Cars SET status = ? WHERE id = ?";
        Connection connection = databaseConnection.getConnection();

        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, status.name());
            statement.setString(2, id);
            statement.executeUpdate();
        }
    }

    @Override
    public Optional<Car> findById(String id) throws SQLException {
        String sqlQuery = "SELECT * FROM Cars WHERE id = ?";
        Connection connection = databaseConnection.getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sqlQuery)) {
            statement.setString(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Car car = new Car();
                    car.setId(resultSet.getString("id"));
                    car.setLicencePlate(resultSet.getString("licence_plate"));
                    car.setBrand(resultSet.getString("brand"));
                    car.setModel(resultSet.getString("model"));
                    car.setCategory(resultSet.getString("category"));
                    car.setStatus(CarStatus.valueOf(resultSet.getString("status")));
                    return Optional.of(car);
                }
            }
        }
        return Optional.empty();
    }
}
