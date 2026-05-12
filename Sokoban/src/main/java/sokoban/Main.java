package sokoban;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.image.Image;


import java.io.IOException;

public class Main extends Application {
    private static final int width =1024;
    private static final  int height = 640;

    private static final int Colums=16;
    private static final int Row=10;


    private Field[][] gameField = new Field[Colums][Row];
    private Player player =new Player();

    @Override
    public void start(Stage stage) throws IOException {

        GameCanvas gameCanvas = new GameCanvas(width, height);


        createGameField();

        Pane root = new Pane();

        root.getChildren().add(gameCanvas);

        gameCanvas.draw(gameField, player);

        Scene scene = new Scene(root, width, height);

        stage.setTitle("Sokoban");
        stage.setScene(scene);

        stage.show();
    }

    private void createGameField() {

            for (int i = 0; i < Colums; i++) {
                for (int j = 0; j < Row; j++) {
                    gameField[i][j] = new Ground();
                    if (i==Colums-1 || j==0||i==0|| j==Row-1){
                        gameField[i][j] = new Wall();
                    }
                }
            }
        gameField[5][5]= player;

        }
}
