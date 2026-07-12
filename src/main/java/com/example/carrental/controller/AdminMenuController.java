package com.example.carrental.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class AdminMenuController {
    @FXML
    private Label ordersLabel;

    @FXML
    private Label logoutLabel;

    @FXML
    private Label carsLabel;

    @FXML
    private Label customersLabel;

    @FXML
    private Label usersLabel;

    @FXML
    private Label rentalsLabel;

    @FXML
    private Label statisticsLabel;

    @FXML
    private AnchorPane contentPane;

    @FXML
    public void initialize() {
        usersLabel.setOnMouseClicked(event -> loadView("/com/example/carrental/users-view.fxml"));
        carsLabel.setOnMouseClicked(event -> loadView("/com/example/carrental/car-view.fxml"));
        customersLabel.setOnMouseClicked(event -> loadView("/com/example/carrental/customers-view.fxml"));
        ordersLabel.setOnMouseClicked(event -> loadView("/com/example/carrental/orders-view.fxml"));
        rentalsLabel.setOnMouseClicked(event -> loadView("/com/example/carrental/rentals-view.fxml"));
        logoutLabel.setOnMouseClicked(event -> handleLogout());
    }

    private void loadView(String path) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
            Node view = loader.load();
            
            contentPane.getChildren().setAll(view);
            
            AnchorPane.setTopAnchor(view, 0.0);
            AnchorPane.setBottomAnchor(view, 0.0);
            AnchorPane.setLeftAnchor(view, 0.0);
            AnchorPane.setRightAnchor(view, 0.0);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleLogout() {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/carrental/login-page.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) logoutLabel.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Car Rental - Login");
            stage.centerOnScreen();

            System.out.println("User logged out successfully.");
        } catch (IOException e) {
            System.err.println("Error loading login screen.");
            e.printStackTrace();
        }
    }
}


