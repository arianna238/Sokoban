package sokoban;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import java.io.InputStream;

import java.io.InputStream;

public abstract class Field {

    public static final int Size=64;

    private Image image;

    public Field(String imageName) {
        InputStream bild = getClass().getResourceAsStream("/" + imageName);
        image = new Image(bild);
    }
    public void draw(GraphicsContext gc,int colum, int row){
        gc.drawImage(image,colum*Size,row*Size,Size,Size);
    }
    protected void setImage(String imageName){
        InputStream bild = getClass().getResourceAsStream("/" + imageName);
        image = new Image(bild);
    }
}
