module org.example.atmproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.atmproject to javafx.fxml;
    exports org.example.atmproject;
}