package maven.example.com.projectgame4;

import java.net.URL;
import java.nio.file.FileAlreadyExistsException;
import java.util.ResourceBundle;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class HelloController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView bg1, bg2, player, enemy;

    @FXML
    private Label labelPause, labelLose, scoreCount;

    private final int BG_WIDTH = 711;

    private ParallelTransition parallelTransition;
    private TranslateTransition enemyTransition;

    public static boolean jump = false;
    public static boolean right = false;
    public static boolean left = false;
    public static boolean isPause = false;

    private int playerSpeed = 3, jumpDownSpeed = 4, scoreCountValue = 0;

    private TranslateTransition bgOneTransition, bgTwoTransition;

    AnimationTimer timer = new AnimationTimer() {
        @Override
        public void handle(long l) { //все, что записано в handle, будет выполяться каждый фрейм в игре
            if(jump && player.getLayoutY() > 170f)
                player.setLayoutY(player.getLayoutY() - playerSpeed);
            else if(player.getLayoutY() <= 247f) {
                jump = false;
                player.setLayoutY(player.getLayoutY() + jumpDownSpeed);
            }
            if(right && player.getLayoutX() < 200f)
                player.setLayoutX(player.getLayoutX() + playerSpeed); //setLayout - меняет значение
            if(left && player.getLayoutX() > 28f)
                player.setLayoutX(player.getLayoutX() - playerSpeed);

            if(isPause && !labelPause.isVisible()) {
                playerSpeed = 0;
                jumpDownSpeed = 0;
                parallelTransition.pause();
                labelPause.setVisible(true);
                enemyTransition.pause();
            } else if(!isPause && labelPause.isVisible()) {
                playerSpeed = 3;
                jumpDownSpeed = 5;
                parallelTransition.play();
                labelPause.setVisible(false);
                enemyTransition.play();
            }

            if(player.getBoundsInParent().intersects(enemy.getBoundsInParent())) { //intersects - пересекаются ли объекты
                labelLose.setVisible(true);
                playerSpeed = 0;
                jumpDownSpeed = 0;
                parallelTransition.pause();
                enemyTransition.pause();
                scoreCount.setText("" + scoreCountValue);
            } else {
                scoreCountValue += 1;
                scoreCount.setText("" + scoreCountValue);
            }

        }
    };

    @FXML
    void initialize() {
        bgOneTransition = new TranslateTransition(Duration.millis(5000), bg1);
        bgOneTransition.setFromX(0);
        bgOneTransition.setToX(BG_WIDTH * -1);
        bgOneTransition.setInterpolator(Interpolator.LINEAR); //указываем, какой будет наша анимация (линейной, с затуханием и т д)

        bgTwoTransition = new TranslateTransition(Duration.millis(5000), bg2);
        bgTwoTransition.setFromX(0);
        bgTwoTransition.setToX(BG_WIDTH * -1);
        bgTwoTransition.setInterpolator(Interpolator.LINEAR); //указываем, какой будет наша анимация (линейной, с затуханием и т д)

        enemyTransition = new TranslateTransition(Duration.millis(3500), enemy);
        enemyTransition.setFromX(0);
        enemyTransition.setToX(BG_WIDTH * -1 - 100);
        enemyTransition.setInterpolator(Interpolator.LINEAR); //указываем, какой будет наша анимация (линейной, с затуханием и т д)
        enemyTransition.setCycleCount(Animation.INDEFINITE);
        enemyTransition.play();

        parallelTransition = new ParallelTransition(bgOneTransition, bgTwoTransition);
        parallelTransition.setCycleCount(Animation.INDEFINITE); //какое кол-во раз будет повторяться анимация
        parallelTransition.play();

        timer.start();

    }

}
