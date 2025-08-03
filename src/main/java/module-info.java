module student.course.registration.system {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.studentregistration.app to javafx.graphics, javafx.fxml;
    opens com.studentregistration.controller to javafx.fxml;
    opens com.studentregistration.model to javafx.base;

    exports com.studentregistration.app;
}

