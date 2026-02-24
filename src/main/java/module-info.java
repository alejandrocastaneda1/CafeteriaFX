module org.example.cafeteriafx {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.cafeteriafx to javafx.fxml;
    opens org.example.cafeteriafx.controller to javafx.fxml;

    exports org.example.cafeteriafx;
}