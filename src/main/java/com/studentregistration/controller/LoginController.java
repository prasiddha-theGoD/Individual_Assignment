package com.studentregistration.controller;

import com.studentregistration.app.MainApp;
import com.studentregistration.model.UserData;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LoginController {
    private MainApp mainApp;
    private TextField usernameField;
    private PasswordField passwordField;

    public LoginController(MainApp mainApp) {
        this.mainApp = mainApp;
    }

    public Scene createScene() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: #f0f0f0;");

        // Title
        Label titleLabel = new Label("Student Course Registration System");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setStyle("-fx-text-fill: #2c3e50;");

        // Login form
        GridPane loginForm = new GridPane();
        loginForm.setAlignment(Pos.CENTER);
        loginForm.setHgap(10);
        loginForm.setVgap(15);
        loginForm.setPadding(new Insets(30));
        loginForm.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);");

        Label loginTitle = new Label("Login");
        loginTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        loginTitle.setStyle("-fx-text-fill: #34495e;");
        loginForm.add(loginTitle, 0, 0, 2, 1);

        Label usernameLabel = new Label("Username:");
        usernameLabel.setFont(Font.font("Arial", 14));
        loginForm.add(usernameLabel, 0, 1);

        usernameField = new TextField();
        usernameField.setPromptText("Enter username");
        usernameField.setPrefWidth(200);
        usernameField.setStyle("-fx-padding: 8; -fx-border-color: #bdc3c7; -fx-border-radius: 5;");
        loginForm.add(usernameField, 1, 1);

        Label passwordLabel = new Label("Password:");
        passwordLabel.setFont(Font.font("Arial", 14));
        loginForm.add(passwordLabel, 0, 2);

        passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        passwordField.setPrefWidth(200);
        passwordField.setStyle("-fx-padding: 8; -fx-border-color: #bdc3c7; -fx-border-radius: 5;");
        loginForm.add(passwordField, 1, 2);

        Button loginButton = new Button("Login");
        loginButton.setPrefWidth(100);
        loginButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-padding: 10; -fx-border-radius: 5; -fx-background-radius: 5;");
        loginButton.setOnAction(e -> handleLogin());
        loginForm.add(loginButton, 1, 3);

        // Instructions
        Label instructionsLabel = new Label("Default credentials: username = 'student', password = 'password'");
        instructionsLabel.setFont(Font.font("Arial", 12));
        instructionsLabel.setStyle("-fx-text-fill: #7f8c8d;");

        root.getChildren().addAll(titleLabel, loginForm, instructionsLabel);

        // Handle Enter key press
        passwordField.setOnAction(e -> handleLogin());

        return new Scene(root, 600, 500);
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Please enter both username and password.", Alert.AlertType.ERROR);
            return;
        }

        if (UserData.validateLogin(username, password)) {
            mainApp.showDashboardScene();
        } else {
            showAlert("Login Failed", "Invalid username or password. Please try again.", Alert.AlertType.ERROR);
            passwordField.clear();
        }
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

