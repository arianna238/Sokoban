package com.example.ubung;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.awt.*;

public class Temperatur extends Canvas {
    public Temperatur (){   //Es ist ein Konstruktor und wird automatisch aufgerufen
        // es hat kein Rückgabetyp
        super(240,150);
        draw();
    }

    private int temperature;

    public void updateTemperature (int temperature){//Er bekommt den Wer von außen
        this.temperature=temperature;
        draw();
    }

    private void draw (){ //Hier gibt es kein Atribut weil die methode es aus der klassen kennt
        GraphicsContext gc = getGraphicsContext2D();
        gc.clearRect(0, 0, getWidth(), getHeight()); // beim löschen immer null
        gc.setFill(Color.PINK);
        gc.fillRect(0,0,getWidth(),getHeight());
        gc.fillText("Neue Temperatur: "+temperature,10,70);
    }














}
   /** private int hours=0;
    private int minuten=0;

    public WatchCanvas(){ //Konstruktor    --> es ist public weil andere klassen dürfen die methode benutzen
        super(300,150);
        draw();
    }

    public void updateHour(int hours){
        this.hours=hours;// wenn der aich als parameter hours ist
        draw();
        //hours=newHours; (int newHours)
    }

    public void updateMinutes (int minuten){
        this.minuten=minuten;       //Wenn es aufgerufen soll dann: watchCanvas.updateMinutes(s2.getValue());  set und get
                                    // benutzt man wenn man auf private Atributte zugreifen will
        draw();
    }

    private void draw(){ //Nur diese klasse selbst benutzt die Methode// Es ist void weil sie nichts zurückgibt nur etwas macht
        GraphicsContext gc= getGraphicsContext2D(); //Diese Methode ist innerhalb von Canvas // Es ist wichtig wenn wir zeichenen wollen

        gc.clearRect(0,0,getWidth(),getHeight()); // hier löschen wir was gezeichet wurde

        gc.setFill(Color.LAVENDER);
        gc.fillRect(0,0,getWidth(),getHeight());

        gc.setFill(Color.BLUE);
        gc.fillText(hours + ":" + minuten, 120,75); //Schreibe den Text auf Canvas bei Position x y
    }

}

/**
 public void setMinutes(int minutes) {      ------> Beispiele für set und get
 if (minutes >= 0 && minutes <= 59) {
 this.minutes = minutes;
 }
 }

 Person p = new Person();

 p.setName("Salome");

 System.out.println(p.getName());



 */

