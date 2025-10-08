module com.example.demo1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;
    requires mysql.connector.java;
    requires fontawesomefx;
    requires java.management;
    requires controlsfx;


    opens entities to javafx.base;
    exports com.example.demo1;
    opens com.example.demo1 to javafx.fxml;
}