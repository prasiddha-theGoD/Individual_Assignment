package com.studentregistration.controller;

import com.studentregistration.app.MainApp;
import com.studentregistration.model.Student;
import com.studentregistration.model.UserData;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ProfileController {
    private MainApp mainApp;
    private TextField nameField;
    private TextField emailField;
    private TextField programField;
    private TextField semesterField;

    public ProfileController(MainApp mainApp) {
        this.mainApp = mainApp;
    }

    public Scene createScene() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #ecf0f1;");

        // Title
        Label titleLabel = new Label("Student Profile");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setStyle("-fx-text-fill: #2c3e50;");

        // Profile form
        VBox formContainer = new VBox(20);
        formContainer.setAlignment(Pos.CENTER);
        formContainer.setPadding(new Insets(30));
        formContainer.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);");
        formContainer.setMaxWidth(500);

        GridPane profileForm = new GridPane();
        profileForm.setAlignment(Pos.CENTER);
        profileForm.setHgap(15);
        profileForm.setVgap(20);

        // Name field
        Label nameLabel = new Label("Name:");
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        nameField = new TextField();
        nameField.setPrefWidth(250);
        nameField.setStyle("-fx-padding: 10; -fx-border-color: #bdc3c7; -fx-border-radius: 5;");
        profileForm.add(nameLabel, 0, 0);
        profileForm.add(nameField, 1, 0);

        // Email field
        Label emailLabel = new Label("Email:");
        emailLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        emailField = new TextField();
        emailField.setPrefWidth(250);
        emailField.setStyle("-fx-padding: 10; -fx-border-color: #bdc3c7; -fx-border-radius: 5;");
        profileForm.add(emailLabel, 0, 1);
        profileForm.add(emailField, 1, 1);

        // Program field
        Label programLabel = new Label("Program:");
        programLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        programField = new TextField();
        programField.setPrefWidth(250);
        programField.setStyle("-fx-padding: 10; -fx-border-color: #bdc3c7; -fx-border-radius: 5;");
        profileForm.add(programLabel, 0, 2);
        profileForm.add(programField, 1, 2);

        // Semester field
        Label semesterLabel = new Label("Semester:");
        semesterLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        semesterField = new TextField();
        semesterField.setPrefWidth(250);
        semesterField.setStyle("-fx-padding: 10; -fx-border-color: #bdc3c7; -fx-border-radius: 5;");
        profileForm.add(semesterLabel, 0, 3);
        profileForm.add(semesterField, 1, 3);

        // Buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);

        Button saveButton = new Button("Save Changes");
        saveButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-padding: 10 20; -fx-border-radius: 5; -fx-background-radius: 5;");
        saveButton.setOnAction(e -> handleSave());

        Button backButton = new Button("Back to Dashboard");
        backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-padding: 10 20; -fx-border-radius: 5; -fx-background-radius: 5;");
        backButton.setOnAction(e -> mainApp.showDashboardScene());

        buttonBox.getChildren().addAll(saveButton, backButton);

        formContainer.getChildren().addAll(profileForm, buttonBox);

        root.getChildren().addAll(titleLabel, formContainer);

        // Load current student data
        loadStudentData();

        return new Scene(root, 700, 550);
    }

    private void loadStudentData() {
        Student student = UserData.getCurrentStudent();
        if (student != null) {
            nameField.setText(student.getName());
            emailField.setText(student.getEmail());
            programField.setText(student.getProgram());
            semesterField.setText(student.getSemester());
        }
    }

    private void handleSave() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String program = programField.getText().trim();
        String semester = semesterField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || program.isEmpty() || semester.isEmpty()) {
            showAlert("Error", "All fields are required.", Alert.AlertType.ERROR);
            return;
        }

        if (!isValidEmail(email)) {
            showAlert("Error", "Please enter a valid email address.", Alert.AlertType.ERROR);
            return;
        }

        Student student = UserData.getCurrentStudent();
        student.setName(name);
        student.setEmail(email);
        student.setProgram(program);
        student.setSemester(semester);

        UserData.saveData();

        showAlert("Success", "Profile updated successfully!", Alert.AlertType.INFORMATION);
    }

    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

