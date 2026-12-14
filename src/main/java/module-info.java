module com.example.holamundojavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.holamundojavafx to javafx.fxml;
    exports com.example.holamundojavafx;
}