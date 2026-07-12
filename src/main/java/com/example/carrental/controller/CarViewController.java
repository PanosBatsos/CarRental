package com.example.carrental.controller;

import com.example.carrental.model.Car;
import com.example.carrental.model.CarStatus;
import com.example.carrental.service.CarService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.List;

public class CarViewController {
    @FXML
    private TableView<Car> carTableView;

    @FXML
    private TableColumn<Car, String> idColumn;

    @FXML
    private TableColumn<Car, String> licencePlateColumn;

    @FXML
    private TableColumn<Car, String> brandColumn;

    @FXML
    private TableColumn<Car, String> modelColumn;

    @FXML
    private TableColumn<Car, String> categoryColumn;

    @FXML
    private TableColumn<Car, String> statusColumn;

    @FXML
    private TextField licencePlateTextField;

    @FXML
    private TextField brandTextField;

    @FXML
    private TextField modelTextField;

    @FXML
    private TextField categoryTextField;

    @FXML
    private ComboBox<CarStatus> statusComboBox;

    @FXML
    private Label messageLabel;

    @FXML
    private Button createButton;

    @FXML
    private Button modifyButton;

    @FXML
    private Button deleteButton;

    private final CarService carService;

    public CarViewController() throws SQLException {
        this.carService = new CarService();
    }

    @FXML
    public void initialize() throws SQLException {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        licencePlateColumn.setCellValueFactory(new PropertyValueFactory<>("licencePlate"));
        brandColumn.setCellValueFactory(new PropertyValueFactory<>("brand"));
        modelColumn.setCellValueFactory(new PropertyValueFactory<>("model"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        statusComboBox.getItems().setAll(CarStatus.values());

        carTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                fillForm(newValue);
                messageLabel.setText("Car selected: " + newValue.getBrand() + " " + newValue.getModel());
            }
        });

        loadCarsToTable();
    }

    public void createCar()  {
        Car car = getTextFields();
        if (car.getStatus() == null || car.getLicencePlate().isEmpty()
                || car.getBrand().isEmpty() || car.getModel().isEmpty()
                || car.getCategory().isEmpty()) {
            messageLabel.setText("Please fill all fields and select a status!");
            return;
        }


        try {
            carService.create(car);

            clearTextFields();

            loadCarsToTable();
            messageLabel.setText("Car " + car.getBrand() + " " + car.getModel() + " created and persisted successfully!");
        } catch (SQLException e) {
            messageLabel.setText("Error with the creation of the car! Try with different licence plate...");
        }
    }

    public void modifyCar() {
        Car car = carTableView.getSelectionModel().getSelectedItem();

        if (car == null) {
            messageLabel.setText("Please select a car from the table!");
            return;
        }

        String licencePlate = car.getLicencePlate();
        car.setLicencePlate(licencePlateTextField.getText().trim());
        car.setBrand(brandTextField.getText().trim());
        car.setModel(modelTextField.getText().trim());
        car.setCategory(categoryTextField.getText().trim());
        car.setStatus(statusComboBox.getValue());

        try {
            carService.modify(car, licencePlate);
            clearTextFields();
            loadCarsToTable();
            carTableView.refresh();
            messageLabel.setText("Car modified successfully!");
        } catch (SQLException e) {
            messageLabel.setText("Error updating the car! Try with different licence plate...");
        }
    }

    public void deleteCar() {
        Car car = carTableView.getSelectionModel().getSelectedItem();

        if (car == null) {
            messageLabel.setText("You didn't select a car to delete!");
            return;
        }

        String id = car.getId();

        try {
            carService.deleteById(id);
            clearTextFields();
            loadCarsToTable();
            messageLabel.setText("Car deleted successfully!");
        } catch (SQLException e) {
            messageLabel.setText("Error with the deletion of the car!");
        }
    }

    private void loadCarsToTable() throws SQLException {
        List<Car> cars = carService.loadAllCars();

        ObservableList<Car> carsObservableList = FXCollections.observableArrayList(cars);

        carTableView.setItems(carsObservableList);

    }

    private Car getTextFields() {
        Car car = new Car();
        car.setLicencePlate(licencePlateTextField.getText().trim());
        car.setBrand(brandTextField.getText().trim());
        car.setCategory(categoryTextField.getText().trim());
        car.setModel(modelTextField.getText().trim());
        car.setStatus(statusComboBox.getValue());
        return car;
    }

    private void fillForm(Car car) {
        licencePlateTextField.setText(car.getLicencePlate());
        modelTextField.setText(car.getModel());
        brandTextField.setText(car.getBrand());
        categoryTextField.setText(car.getCategory());
        statusComboBox.setValue(car.getStatus());
    }

    private void clearTextFields() {
        categoryTextField.clear();
        brandTextField.clear();
        modelTextField.clear();
        licencePlateTextField.clear();
        statusComboBox.setValue(null);
    }
}
