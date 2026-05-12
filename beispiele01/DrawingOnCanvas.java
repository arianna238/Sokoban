package fp26.javafxbeispiele;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import javafx.stage.Stage;

public class DrawingOnCanvas extends Application {

    public void start(Stage primaryStage) {
        primaryStage.setTitle("Drawing on Canvas");
        Group root = new Group();
        Canvas canvas = new Canvas(300, 200);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.BLUE);
        gc.fillOval(60, 10, 180, 180);
        gc.setFill(Color.WHITE);
        gc.fillOval(100, 60, 30, 30);
        gc.fillOval(170, 60, 30, 30);
        gc.setStroke(Color.RED);
        gc.setLineWidth(5);
        gc.strokeArc(100, 50, 100, 100, 200, 140, ArcType.OPEN);
        root.getChildren().add(canvas);
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[ ] args){ launch(args); }

}
