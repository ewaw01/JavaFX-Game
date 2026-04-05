package maven.example.com.projectgame4;

import javafx.application.Application;
import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 711, 400);
//        stage.initStyle(StageStyle.UNDECORATED);
        stage.setScene(scene);

        //пишем это здесь, т к тут есть объект scene - сцена, который отвечает за все, что происходит
        scene.setOnKeyPressed(e -> {
            if(e.getCode() == KeyCode.SPACE && !HelloController.jump)
                HelloController.jump = true;
            if(e.getCode() == KeyCode.A) //проверяем код клавиши на которую мы нажали (есть удобное перечисление KeyCode в котором есть все клавиши)
                HelloController.left = true;
            if(e.getCode() == KeyCode.D)
                HelloController.right = true;
        }); //метод - обработчик действия от нажатия
        //так же обработаем момент отпускания клавиши:
        scene.setOnKeyReleased(e -> {
            if(e.getCode() == KeyCode.A)
                HelloController.left = false;
            if(e.getCode() == KeyCode.D)
                HelloController.right = false;

            if(e.getCode() == KeyCode.ESCAPE)
                HelloController.isPause = !HelloController.isPause;
        });

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}