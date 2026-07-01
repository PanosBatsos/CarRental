package com.example.carrental.controller;

import com.example.carrental.model.Role;
import com.example.carrental.model.User;
import com.example.carrental.service.UserService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class UsersViewController {
    @FXML
    private TableView<User> usersTable;

    @FXML
    private TableColumn<User, String> idColumn;

    @FXML
    private TableColumn<User, String> usernameColumn;

    @FXML
    private TableColumn<User, String> roleColumn;

    @FXML
    private TableColumn<User, String> createdAtColumn;

    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private ComboBox<Role> roleComboBox;

    @FXML
    private Button createButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Button modifyButton;

    @FXML
    private Label messageLabel;

    private final UserService userService;


    public UsersViewController() throws SQLException {
        userService = new UserService();
    }

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        createdAtColumn.setCellValueFactory(new PropertyValueFactory<>("createdAt"));

        roleComboBox.getItems().setAll(Role.values());

        usersTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                fillForm(newValue);
                messageLabel.setText("User selected: " + newValue.getUsername());
            }
        });

        loadUsersToTable();
    }

    private void loadUsersToTable() {
        try {
            List<User> users = userService.loadAllUsers();

            ObservableList<User> userObservableList = FXCollections.observableArrayList(users);

            usersTable.setItems(userObservableList);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void fillForm(User user) {
        usernameTextField.setText(user.getUsername());
        passwordField.setText("");
        roleComboBox.setValue(user.getRole());
    }

    public void createUser() {
        if (validateForm()) {
            User user = new User();
            user.setUsername(usernameTextField.getText());
            user.setPassword(passwordField.getText());
            user.setRole(roleComboBox.getValue());

            try {
                userService.save(user);

                usernameTextField.clear();
                passwordField.clear();
                roleComboBox.setValue(null);

                loadUsersToTable();

                messageLabel.setText("The user: "+ user.getUsername() + " created and persisted successfully!");
            } catch (SQLException e) {
                e.printStackTrace();
                messageLabel.setText("Error with the creation of this user! Try different username...");
            }
        }
    }

    public void modifyUser() {
        User user = usersTable.getSelectionModel().getSelectedItem();


        if (user == null) {
            messageLabel.setText("You didn't select a user");
            return;
        }

        user.setUsername(usernameTextField.getText());
        user.setRole(roleComboBox.getValue());

        if (!passwordField.getText().isEmpty()) {
            user.setPassword(passwordField.getText());
        } else {
            user.setPassword(null);
        }

        try {
            userService.modify(user);

            usernameTextField.clear();
            passwordField.clear();
            roleComboBox.setValue(null);
            loadUsersToTable();

            messageLabel.setText("User modified successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
            messageLabel.setText("Error with the modification of the user!");
        }
    }

    public void deleteUser() {
        User user = usersTable.getSelectionModel().getSelectedItem();


        if (user == null) {
            messageLabel.setText("You didn't select a user");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Confirmation");
        alert.setHeaderText("Delete user: " + user.getUsername());
        alert.setContentText("Are you sure you want to delete this user? This action cannot be undone.");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                userService.deleteById(user.getId());

                usernameTextField.clear();
                passwordField.clear();
                roleComboBox.setValue(null);
                loadUsersToTable();

                messageLabel.setText("User: " + user.getUsername() + " deleted successfully!");
            } catch (SQLException e) {
                e.printStackTrace();
                messageLabel.setText("Error with the deletion of this user!");
            }
        }
    }

    private boolean validateForm() {
        return !usernameTextField.getText().isEmpty() &&
                !passwordField.getText().isEmpty() &&
                roleComboBox.getValue() != null;
    }
}
