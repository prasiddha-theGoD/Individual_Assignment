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

public class DashboardController {
    private MainApp mainApp;

    public DashboardController(MainApp mainApp) {
        this.mainApp = mainApp;
    }

    public Scene createScene() {
        VBox root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background-color: #ecf0f1;");

        // Welcome message
        Label welcomeLabel = new Label("Welcome, " + UserData.getCurrentStudent().getName() + "!");
        welcomeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        welcomeLabel.setStyle("-fx-text-fill: #2c3e50;");

        Label subtitleLabel = new Label("Student Course Registration Dashboard");
        subtitleLabel.setFont(Font.font("Arial", 16));
        subtitleLabel.setStyle("-fx-text-fill: #7f8c8d;");

        // Navigation buttons
        GridPane buttonGrid = new GridPane();
        buttonGrid.setAlignment(Pos.CENTER);
        buttonGrid.setHgap(20);
        buttonGrid.setVgap(20);
        buttonGrid.setPadding(new Insets(30));

        Button profileButton = createNavigationButton("View Profile", "👤");
        profileButton.setOnAction(e -> mainApp.showProfileScene());

        Button registerButton = createNavigationButton("Register Course", "📚");
        registerButton.setOnAction(e -> mainApp.showRegisterCourseScene());

        Button viewCoursesButton = createNavigationButton("View Courses", "📋");
        viewCoursesButton.setOnAction(e -> mainApp.showViewCoursesScene());

        Button logoutButton = createNavigationButton("Logout", "🚪");
        logoutButton.setOnAction(e -> {
            UserData.saveData();
            mainApp.showLoginScene();
        });

        // Arrange buttons in a 2x2 grid
        buttonGrid.add(profileButton, 0, 0);
        buttonGrid.add(registerButton, 1, 0);
        buttonGrid.add(viewCoursesButton, 0, 1);
        buttonGrid.add(logoutButton, 1, 1);

        // Student info summary
        VBox infoBox = new VBox(10);
        infoBox.setAlignment(Pos.CENTER);
        infoBox.setPadding(new Insets(20));
        infoBox.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);");

        Label infoTitle = new Label("Quick Info");
        infoTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        infoTitle.setStyle("-fx-text-fill: #34495e;");

        Label programLabel = new Label("Program: " + UserData.getCurrentStudent().getProgram());
        Label semesterLabel = new Label("Semester: " + UserData.getCurrentStudent().getSemester());
        Label coursesLabel = new Label("Registered Courses: " + UserData.getCurrentStudent().getRegisteredCourses().size());

        programLabel.setFont(Font.font("Arial", 14));
        semesterLabel.setFont(Font.font("Arial", 14));
        coursesLabel.setFont(Font.font("Arial", 14));

        infoBox.getChildren().addAll(infoTitle, programLabel, semesterLabel, coursesLabel);

        root.getChildren().addAll(welcomeLabel, subtitleLabel, buttonGrid, infoBox);

        return new Scene(root, 800, 600);
    }

    private Button createNavigationButton(String text, String icon) {
        Button button = new Button(icon + "\n" + text);
        button.setPrefSize(150, 100);
        button.setFont(Font.font("Arial", 14));
        button.setStyle(
            "-fx-background-color: #3498db; " +
            "-fx-text-fill: white; " +
            "-fx-border-radius: 10; " +
            "-fx-background-radius: 10; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 2);"
        );

        // Hover effect
        button.setOnMouseEntered(e -> button.setStyle(
            "-fx-background-color: #2980b9; " +
            "-fx-text-fill: white; " +
            "-fx-border-radius: 10; " +
            "-fx-background-radius: 10; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 8, 0, 0, 3);"
        ));

        button.setOnMouseExited(e -> button.setStyle(
            "-fx-background-color: #3498db; " +
            "-fx-text-fill: white; " +
            "-fx-border-radius: 10; " +
            "-fx-background-radius: 10; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 0, 2);"
        ));

        return button;
    }
}

