package sokoban;

import javafx.scene.image.Image;

public class Player extends Field {
    public Player() {
        super("player_down.png");
    }

    public void playerRight(){
        setImage("player_right.png");
    }
    public void playerLeft(){
        setImage("player_left.png");
    }
    public void playerDown(){
        setImage("player_down.png");
    }
    public void playerUp(){
        setImage("player_up.png");
    }
}