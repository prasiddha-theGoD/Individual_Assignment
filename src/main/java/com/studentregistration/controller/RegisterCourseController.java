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
import javafx.scene.control.cell.CheckBoxListCell;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;
import java.util.List;

public class RegisterCourseController {
    private MainApp mainApp;
    private ListView<Course> courseListView;
    private ObservableList<Course> availableCourses;
    private List<Course> selectedCourses;

    public RegisterCourseController(MainApp mainApp) {
        this.mainApp = mainApp;
        this.selectedCourses = new ArrayList<>();
    }

    public Scene createScene() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #ecf0f1;");

        // Title
        Label titleLabel = new Label("Register for Courses");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setStyle("-fx-text-fill: #2c3e50;");

        // Main container
        VBox mainContainer = new VBox(20);
        mainContainer.setAlignment(Pos.CENTER);
        mainContainer.setPadding(new Insets(30));
        mainContainer.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);");
        mainContainer.setMaxWidth(600);

        // Instructions
        Label instructionsLabel = new Label("Select courses you want to register for:");
        instructionsLabel.setFont(Font.font("Arial", 14));
        instructionsLabel.setStyle("-fx-text-fill: #34495e;");

        // Course list with checkboxes
        availableCourses = FXCollections.observableArrayList();
        loadAvailableCourses();

        courseListView = new ListView<>(availableCourses);
        courseListView.setPrefHeight(300);
        courseListView.setCellFactory(CheckBoxListCell.forListView(course -> {
            // Create a boolean property for each course
            javafx.beans.property.BooleanProperty selected = new javafx.beans.property.SimpleBooleanProperty();
            selected.addListener((obs, wasSelected, isNowSelected) -> {
                if (isNowSelected) {
                    if (!selectedCourses.contains(course)) {
                        selectedCourses.add(course);
                    }
                } else {
                    selectedCourses.remove(course);
                }
            });
            return selected;
        }));

        // Custom cell factory to show course details
        courseListView.setCellFactory(listView -> new ListCell<Course>() {
            private CheckBox checkBox = new CheckBox();
            private VBox content = new VBox(5);
            private Label nameLabel = new Label();
            private Label descLabel = new Label();

            {
                nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                descLabel.setFont(Font.font("Arial", 12));
                descLabel.setStyle("-fx-text-fill: #7f8c8d;");
                content.getChildren().addAll(nameLabel, descLabel);

                HBox cellContent = new HBox(10);
                cellContent.setAlignment(Pos.CENTER_LEFT);
                cellContent.getChildren().addAll(checkBox, content);
                setGraphic(cellContent);

                checkBox.setOnAction(e -> {
                    Course course = getItem();
                    if (course != null) {
                        if (checkBox.isSelected()) {
                            if (!selectedCourses.contains(course)) {
                                selectedCourses.add(course);
                            }
                        } else {
                            selectedCourses.remove(course);
                        }
                    }
                });
            }

            @Override
            protected void updateItem(Course course, boolean empty) {
                super.updateItem(course, empty);
                if (empty || course == null) {
                    setGraphic(null);
                } else {
                    nameLabel.setText(course.getCourseName() + " (" + course.getCourseId() + ")");
                    descLabel.setText(course.getDescription());
                    
                    // Check if already registered
                    Student student = UserData.getCurrentStudent();
                    boolean alreadyRegistered = student.getRegisteredCourses().contains(course);
                    checkBox.setSelected(alreadyRegistered);
                    checkBox.setDisable(alreadyRegistered);
                    
                    if (alreadyRegistered) {
                        nameLabel.setStyle("-fx-text-fill: #95a5a6;");
                        descLabel.setText(course.getDescription() + " (Already Registered)");
                    } else {
                        nameLabel.setStyle("-fx-text-fill: #2c3e50;");
                    }
                    
                    setGraphic(checkBox.getParent());
                }
            }
        });

        // Buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);

        Button registerButton = new Button("Register Selected Courses");
        registerButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-padding: 10 20; -fx-border-radius: 5; -fx-background-radius: 5;");
        registerButton.setOnAction(e -> handleRegister());

        Button backButton = new Button("Back to Dashboard");
        backButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-padding: 10 20; -fx-border-radius: 5; -fx-background-radius: 5;");
        backButton.setOnAction(e -> mainApp.showDashboardScene());

        buttonBox.getChildren().addAll(registerButton, backButton);

        mainContainer.getChildren().addAll(instructionsLabel, courseListView, buttonBox);
        root.getChildren().addAll(titleLabel, mainContainer);

        return new Scene(root, 800, 650);
    }

    private void loadAvailableCourses() {
        availableCourses.clear();
        availableCourses.addAll(UserData.getAvailableCourses());
    }

    private void handleRegister() {
        if (selectedCourses.isEmpty()) {
            showAlert("No Selection", "Please select at least one course to register.", Alert.AlertType.WARNING);
            return;
        }

        Student student = UserData.getCurrentStudent();
        int registeredCount = 0;

        for (Course course : selectedCourses) {
            if (!student.getRegisteredCourses().contains(course)) {
                student.addCourse(course);
                registeredCount++;
            }
        }

        if (registeredCount > 0) {
            UserData.saveData();
            showAlert("Success", "Successfully registered for " + registeredCount + " course(s)!", Alert.AlertType.INFORMATION);
            selectedCourses.clear();
            // Refresh the list view to show updated registration status
            courseListView.refresh();
        } else {
            showAlert("No Changes", "No new courses were registered.", Alert.AlertType.INFORMATION);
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

