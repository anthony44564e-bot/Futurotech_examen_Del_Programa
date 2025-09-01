module com.futuretech {
    requires java.sql;
    requires javafx.controls;
    requires javafx.fxml;

    opens com.futuretech to javafx.fxml;
    exports com.futuretech;
}

