module com.example.demo3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.demo3 to javafx.fxml;
    exports com.example.demo3;
    exports org.example.calculator;
    opens org.example.calculator to javafx.fxml;
}