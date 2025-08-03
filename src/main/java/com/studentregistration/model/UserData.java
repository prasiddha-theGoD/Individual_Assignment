package com.studentregistration.model;

import java.io.*;
import java.util.*;

public class UserData {
    private static final String STUDENTS_FILE = "students.txt";
    private static final String COURSES_FILE = "courses.txt";
    private static final String REGISTRATIONS_FILE = "registrations.txt";
    private static final String DELIMITER = ",";

    private static Student currentStudent;
    private static List<Course> availableCourses;

    static {
        availableCourses = new ArrayList<>();
        initializeDefaultData();
    }

    private static void initializeDefaultData() {
        // Initialize default courses
        availableCourses.add(new Course("CS101", "Java Programming", "Introduction to Java programming language"));
        availableCourses.add(new Course("CS201", "Database Management Systems", "Fundamentals of database design and SQL"));
        availableCourses.add(new Course("CS301", "Python Programming", "Python language and its applications"));
        availableCourses.add(new Course("CS401", "Web Development", "HTML, CSS, JavaScript and web frameworks"));
        availableCourses.add(new Course("CS501", "Data Structures", "Fundamental data structures and algorithms"));
        
        // Initialize default student
        currentStudent = new Student("Prasiddha Nepal", "prasiddha@email.com", "Computer Science", "5th Semester");
        
        loadData();
    }

    public static boolean validateLogin(String username, String password) {
        // Simple hardcoded validation as per requirements
        return "prasiddha".equals(username) && "prasiddha123".equals(password);
    }

    public static Student getCurrentStudent() {
        return currentStudent;
    }

    public static void setCurrentStudent(Student student) {
        currentStudent = student;
    }

    public static List<Course> getAvailableCourses() {
        return new ArrayList<>(availableCourses);
    }

    public static void saveData() {
        saveStudentData();
        saveCoursesData();
        saveRegistrationsData();
    }

    public static void loadData() {
        loadStudentData();
        loadCoursesData();
        loadRegistrationsData();
    }

    private static void saveStudentData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(STUDENTS_FILE))) {
            if (currentStudent != null) {
                writer.println(currentStudent.getName() + DELIMITER + 
                              currentStudent.getEmail() + DELIMITER + 
                              currentStudent.getProgram() + DELIMITER + 
                              currentStudent.getSemester());
            }
        } catch (IOException e) {
            System.err.println("Error saving student data: " + e.getMessage());
        }
    }

    private static void saveCoursesData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(COURSES_FILE))) {
            for (Course course : availableCourses) {
                writer.println(course.getCourseId() + DELIMITER + 
                              course.getCourseName() + DELIMITER + 
                              course.getDescription());
            }
        } catch (IOException e) {
            System.err.println("Error saving courses data: " + e.getMessage());
        }
    }

    private static void saveRegistrationsData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(REGISTRATIONS_FILE))) {
            if (currentStudent != null) {
                for (Course course : currentStudent.getRegisteredCourses()) {
                    writer.println(currentStudent.getEmail() + DELIMITER + course.getCourseId());
                }
            }
        } catch (IOException e) {
            System.err.println("Error saving registrations data: " + e.getMessage());
        }
    }

    private static void loadStudentData() {
        File file = new File(STUDENTS_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine();
            if (line != null) {
                String[] parts = line.split(DELIMITER);
                if (parts.length >= 4) {
                    currentStudent = new Student(parts[0], parts[1], parts[2], parts[3]);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading student data: " + e.getMessage());
        }
    }

    private static void loadCoursesData() {
        File file = new File(COURSES_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            availableCourses.clear();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(DELIMITER);
                if (parts.length >= 3) {
                    availableCourses.add(new Course(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading courses data: " + e.getMessage());
        }
    }

    private static void loadRegistrationsData() {
        File file = new File(REGISTRATIONS_FILE);
        if (!file.exists() || currentStudent == null) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            currentStudent.getRegisteredCourses().clear();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(DELIMITER);
                if (parts.length >= 2 && parts[0].equals(currentStudent.getEmail())) {
                    String courseId = parts[1];
                    Course course = availableCourses.stream()
                            .filter(c -> c.getCourseId().equals(courseId))
                            .findFirst()
                            .orElse(null);
                    if (course != null) {
                        currentStudent.addCourse(course);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading registrations data: " + e.getMessage());
        }
    }
}

