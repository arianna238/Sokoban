package com.example.ubung;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.control.SpinnerValueFactory;

import java.awt.*;


public class ubung extends Application {


    public void start(Stage stage) {
        FlowPane root = new FlowPane();

        Label l1 = new Label("Temperatur");

        //Spinner mit Factory
        Spinner<Integer> s1 = new Spinner<>();
        SpinnerValueFactory<Integer> temperaturvalue = new SpinnerValueFactory.IntegerSpinnerValueFactory(-10, 40, 20);
        s1.setValueFactory(temperaturvalue);
        s1.getValueFactory().setWrapAround(true);

        l1.setTextFill(Color.RED);

        Temperatur temperatur = new Temperatur();
        temperatur.updateTemperature(s1.getValue());

        s1.valueProperty().addListener(observable ->{
                System.out.println("Neue Temperatur: "+ s1.getValue());
                temperatur.updateTemperature(s1.getValue());
    });


        root.getChildren().addAll(l1, s1, temperatur);


        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();


    }
}



        /**
        //Übung 2
        HBox root = new HBox();

        Label l1 =new Label("Stunden: ");
        Spinner<Integer> s1 = new Spinner<>();
        SpinnerValueFactory<Integer> stunden = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,3,0);
        s1.setValueFactory(stunden);


        Label l2=new Label("Minuten: ");
        Spinner<Integer> s2 =new Spinner<>();
        SpinnerValueFactory<Integer> minuten =new SpinnerValueFactory.IntegerSpinnerValueFactory(0,4,0);
        s2.setValueFactory(minuten);

        s1.getValueFactory().setWrapAround(true);

        WatchCanvas wc= new WatchCanvas();

        root.getChildren().addAll(l1,s1,l2,s2,wc); //wichtig ist canvas hinzufügen!!

        l1.setTextFill(Color.BLUE);
        l2.setTextFill(Color.RED);


        s1.valueProperty().addListener((observable) ->
                wc.updateHour(s1.getValue()));

        s2.valueProperty().addListener((observable) ->
               wc.updateMinutes(s2.getValue())) ;

        Scene scene=new Scene(root);
        stage.setScene(scene);
        stage.show();

















        /**Pane root = new Pane();

        Canvas canvas=new Canvas(4*64,4*64);

        char[][] level= createGameField();
        printLevel(level);

        Button b1= new Button("Klicken");

        root.getChildren().addAll(canvas,b1);

        int waende = countWalls(level);
        System.out.print("Wände: "+waende);

        findPlayer(level);
        drawGameFiel(canvas,level);


        b1.setOnAction(event->{
            System.out.println("Buttom wurde gecklick");
        });


        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public char[][] createGameField (){
        char[][] level = {
                {'#', '#', '#','#'},
                {'#', '.', '#','#'},
                {'#', 'P', '#','#'},
                {'#', '#', '#','#'}
        };
        return level;
    }

    public void printLevel(char[][] level){
        for (int zeile=0; zeile<level.length;zeile++){
            for (int spalte=0;spalte<level[zeile].length;spalte++){
                System.out.print(level[zeile][spalte]);
            }
            System.out.println();
        }
    }

    public void drawGameFiel(Canvas canvas, char[][]level){
        GraphicsContext gc = canvas.getGraphicsContext2D();
        final int size =64;


        for (int zeile=0; zeile < level.length; zeile++){
            for (int spalte=0; spalte<level[zeile].length; spalte++){
                if (level[zeile][spalte]=='#'){
                    gc.setFill(Color.GRAY);
                }
                if  (level[zeile][spalte]=='.'){
                    gc.setFill(Color.GREEN);
                }
                if (level[zeile][spalte]=='P'){
                    gc.setFill(Color.BLUE);
                }
                gc.fillRect(spalte*size,zeile*size,size,size);
            }
        }

    }

    public int countWalls(char[][] level){
        int count =0;
        for (int zeilen=0;zeilen<level.length;zeilen++){
            for(int spalten=0; spalten<level[zeilen].length;spalten++){
                if (level[zeilen][spalten]=='#') count++;
            }
        }
        return count;
    }

    public void findPlayer(char[][] level){
        for (int zeilen=0;zeilen<level.length;zeilen++){
            for(int spalten=0; spalten<level[zeilen].length;spalten++){
                if (level[zeilen][spalten]=='P') System.out.print("Spieler gefunden bei Zeile " + zeilen + ", Spalte " + spalten);
            }
        }
    } **/




