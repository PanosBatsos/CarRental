package com.example.carrental.controller;

import com.example.carrental.model.Role;
import com.example.carrental.model.User;
import com.example.carrental.service.AuthService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class LoginPageController {
    @FXML
    private TextField usernameTextField;

    @FXML
    private TextField passwordTextField;

    @FXML
    private Button loginButton;

    private final AuthService authService;

    @FXML
    private Label errorLabel;

    public LoginPageController() throws SQLException {
        this.authService = new AuthService();
    }

    public void login() throws SQLException {
        String username = usernameTextField.getText().trim();
        String password = passwordTextField.getText().trim();

        User user = authService.login(username, password);

        if (user != null) {
            String path = "";
            String windowTitle = "";
            System.out.println("Login Successful: " + user.getUsername());
            errorLabel.setVisible(false);
            if (user.getRole().equals(Role.ADMIN)) {
                path = "/com/example/carrental/admin-menu.fxml";
                windowTitle = "Car Rental - Admin Dashboard";
                System.out.println("Role: " + user.getRole());
            } else if (user.getRole().equals(Role.EMPLOYEE)) {
                path = "/com/example/carrental/user-menu.fxml";
                windowTitle = "Car Rental - Staff Dashboard";
                System.out.println("Role: " + user.getRole());
            }

            try {
                FXMLLoader loader = new FXMLLoader(LoginPageController.class.getResource(path));
                Parent root = loader.load();

                Scene newScene = new Scene(root);

                root.applyCss();
                root.layout();

                Stage stage = (Stage) errorLabel.getScene().getWindow();
                stage.setScene(newScene);
                stage.setTitle(windowTitle);
                stage.setResizable(false);

            } catch (IOException e) {
                e.printStackTrace();

            }
        } else {
            System.out.println("Unsuccessful Login!");
            errorLabel.setVisible(true);
        }
    }
}
