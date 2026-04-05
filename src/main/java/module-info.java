module maven.example.com.projectgame4 {
    requires javafx.controls;
    requires javafx.fxml;


    opens maven.example.com.projectgame4 to javafx.fxml;
    exports maven.example.com.projectgame4;
}