package sokoban;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

public class GameCanvas extends Canvas {

    GraphicsContext gc= getGraphicsContext2D();

    GameCanvas(int w, int h){
        super(w,h);
    }

    public void draw (Field[][] gameField,Player player){
        for (int i = 0; i < gameField.length; i++) {
            for (int j = 0; j < gameField[i].length; j++) {
                gameField[i][j].draw(gc,i,j);
            }

        }
    }
}
