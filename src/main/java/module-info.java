module com.example.kontrolinis {
    requires javafx.controls;
    requires javafx.fxml;
    requires lombok;
    requires java.sql;
    requires java.naming;
    requires mysql.connector.j;
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires javafx.graphics;


    opens com.example.kontrolinis to javafx.fxml;
    exports com.example.kontrolinis;
    opens com.example.kontrolinis.model to org.hibernate.orm.core;
    exports com.example.kontrolinis.model;
}