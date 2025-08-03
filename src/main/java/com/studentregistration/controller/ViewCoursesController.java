package com.studentregistration.controller;

import com.studentregistration.app.MainApp;
import com.studentregistration.model.Course;
import com.studentregistration.model.Student;
import com.studentregistration.model.UserData;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ViewCoursesController {
    private MainApp mainApp;
    private TableView<Course> coursesTable;
    private ObservableList<Course> registeredCourses;

    public ViewCoursesController(MainApp mainApp) {
        this.mainApp = mainApp;
    }

    public Scene createScene() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #ecf0f1;");

        // Title
        Label titleLabel = new Label("Registered Courses");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setStyle("-fx-text-fill: #2c3e50;");

        // Main container
        VBox mainContainer = new VBox(20);
        mainContainer.setAlignment(Pos.CENTER);
        mainContainer.setPadding(new Insets(30));
        mainContainer.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);");
        mainContainer.setMaxWidth(700);

        // Course count info
        Label infoLabel = new Label();
        infoLabel.setFont(Font.font("Arial", 14));
        infoLabel.setStyle("-fx-text-fill: #34495e;");

        // Table setup
        coursesTable = new TableView<>();
        coursesTable.setPrefHeight(350);
        
        // Course ID column
        TableColumn<Course, String> idColumn = new TableColumn<>("Course ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        idColumn.setPrefWidth(100);

        // Course Name column
        TableColumn<Course, String> nameColumn = new TableColumn<>("Course Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        nameColumn.setPrefWidth(200);

        // Description column
        TableColumn<Course, String> descColumn = new TableColumn<>("Description");
        descColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
        descColumn.setPrefWidth(300);

        coursesTable.getColumns().addAll(idColumn, nameColumn, descColumn);

        // Load registered courses
        registeredCourses = FXCollections.observableArrayList();
        loadRegisteredCourses();
        coursesTable.setItems(registeredCourses);

        // Update info label
        updateInfoLabel(infoLabel);

        // Buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);

        Button deleteButton = new Button("Delete Selected Course");
        deleteButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-padding: 10 20; -fx-border-radius: 5; -fx-background-radius: 5;");
        deleteButton.setOnAction(e -> handleDeleteCourse());

        Button refreshButton = new Button("Refresh");
        refreshButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-padding: 10 20; -fx-border-radius: 5; -fx-background-radius: 5;");
        refreshButton.setOnAction(e -> {
            loadRegisteredCourses();
            updateInfoLabel(infoLabel);
        });

        Button backButton = new Button("Back to Dashboard");
        backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-padding: 10 20; -fx-border-radius: 5; -fx-background-radius: 5;");
        backButton.setOnAction(e -> mainApp.showDashboardScene());

        buttonBox.getChildren().addAll(deleteButton, refreshButton, backButton);

        // Empty state message
        Label emptyLabel = new Label("No courses registered yet. Go to 'Register Course' to add courses.");
        emptyLabel.setFont(Font.font("Arial", 14));
        emptyLabel.setStyle("-fx-text-fill: #7f8c8d;");
        emptyLabel.setVisible(registeredCourses.isEmpty());

        mainContainer.getChildren().addAll(infoLabel, coursesTable, emptyLabel, buttonBox);

        // Show/hide empty message based on data
        registeredCourses.addListener((javafx.collections.ListChangeListener<Course>) change -> {
            emptyLabel.setVisible(registeredCourses.isEmpty());
            coursesTable.setVisible(!registeredCourses.isEmpty());
        });

        root.getChildren().addAll(titleLabel, mainContainer);

        return new Scene(root, 800, 650);
    }

    private void loadRegisteredCourses() {
        registeredCourses.clear();
        Student student = UserData.getCurrentStudent();
        if (student != null) {
            registeredCourses.addAll(student.getRegisteredCourses());
        }
    }

    private void updateInfoLabel(Label infoLabel) {
        int courseCount = registeredCourses.size();
        infoLabel.setText("Total Registered Courses: " + courseCount);
    }

    private void handleDeleteCourse() {
        Course selectedCourse = coursesTable.getSelectionModel().getSelectedItem();
        if (selectedCourse == null) {
            showAlert("No Selection", "Please select a course to delete.", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirm Deletion");
        confirmAlert.setHeaderText("Delete Course Registration");
        confirmAlert.setContentText("Are you sure you want to unregister from '" + selectedCourse.getCourseName() + "'?");

        confirmAlert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                Student student = UserData.getCurrentStudent();
                student.removeCourse(selectedCourse);
                registeredCourses.remove(selectedCourse);
                UserData.saveData();

                showAlert("Success", "Successfully unregistered from '" + selectedCourse.getCourseName() + "'.", Alert.AlertType.INFORMATION);
            }
        });
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

