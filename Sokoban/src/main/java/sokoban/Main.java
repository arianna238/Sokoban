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

    @Override
    public void start(Stage stage) throws IOException {

        Canvas canvas = new Canvas(width, height);

        createGameField();


        Pane root = new Pane();

        root.getChildren().add(canvas);

        Scene scene = new Scene(root, width, height);

        stage.setTitle("Sokoban");
        stage.setScene(scene);
        stage.show();
    }

    private void createGameField() {

            for (int i = 0; i < Colums; i++) {
                for (int j = 0; j < Row; j++) {
                    gameField[i][j] = new Ground();
                }
            }

        gameField[5][5]= new Player();

        }
}
