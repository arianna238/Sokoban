package sokoban;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.image.Image;


import java.io.IOException;

public class Main extends Application {
    private static final int width =1024;
    public static final  int height = 640;

    private Field[][] gameField = new Field[16][10];

    @Override
    public void start(Stage stage) throws IOException {

        Canvas canvas = new Canvas(width,height);

        Pane  root = new Pane();
        root.getChildren().add(canvas);

        Scene scene= new Scene(root,width,height);

        stage.setTitle("Sokoban");
        stage.setScene(scene);
        stage.show();
    }
}
