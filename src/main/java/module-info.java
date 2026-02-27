module com.example.theway {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jbcrypt;

    opens controller to javafx.fxml; // for controllers
    opens c.model to javafx.base;      // for model if needed
    opens com.example.theway to javafx.graphics, javafx.fxml; // <--- ADD THIS

    exports com.example.theway;
}