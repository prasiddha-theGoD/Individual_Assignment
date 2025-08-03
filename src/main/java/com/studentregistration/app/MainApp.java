package com.studentregistration.app;

import com.studentregistration.controller.*;
import com.studentregistration.model.UserData;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainApp extends Application {
    
    private Stage primaryStage;
    private Scene loginScene;
    private Scene dashboardScene;
    private Scene profileScene;
    private Scene registerCourseScene;
    private Scene viewCoursesScene;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Student Course Registration System");
        
        // Initialize scenes
        initializeScenes();
        
        // Start with login scene
        primaryStage.setScene(loginScene);
        primaryStage.show();
        
        // Save data on application close
        primaryStage.setOnCloseRequest(e -> {
            e.consume();
            showExitConfirmation();
        });
    }

    private void initializeScenes() {
        // Create controllers
        LoginController loginController = new LoginController(this);
        DashboardController dashboardController = new DashboardController(this);
        ProfileController profileController = new ProfileController(this);
        RegisterCourseController registerCourseController = new RegisterCourseController(this);
        ViewCoursesController viewCoursesController = new ViewCoursesController(this);

        // Create scenes
        loginScene = loginController.createScene();
        dashboardScene = dashboardController.createScene();
        profileScene = profileController.createScene();
        registerCourseScene = registerCourseController.createScene();
        viewCoursesScene = viewCoursesController.createScene();
    }

    public void showLoginScene() {
        primaryStage.setScene(loginScene);
    }

    public void showDashboardScene() {
        primaryStage.setScene(dashboardScene);
    }

    public void showProfileScene() {
        primaryStage.setScene(profileScene);
    }

    public void showRegisterCourseScene() {
        primaryStage.setScene(registerCourseScene);
    }

    public void showViewCoursesScene() {
        primaryStage.setScene(viewCoursesScene);
    }

    public void showExitConfirmation() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Exit Confirmation");
        alert.setHeaderText("Are you sure you want to exit?");
        alert.setContentText("All data will be saved before closing.");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                UserData.saveData();
                primaryStage.close();
            }
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}

