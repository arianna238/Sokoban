package sokoban;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

public class GameCanvas extends Canvas {
    GraphicsContext gc = getGraphicsContext2D();

    GameCanvas(int w, int h) {
        super.setWidth(w);
        super.setHeight(h);
    }
    public void draw(Field[][] gamefield, Player player) {
        for(int i=0; i < gamefield.length; i++) {
            for(int j=0; j < gamefield[0].length; j++) {
                gamefield[i][j].draw(gc, i, j);
            }
        }
    }
}
