package fp26.javafxbeispiele;


import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;



/**
 *
 * @author diehl
 */

public class RespondingToClicks extends Application {
  
  public void init() {        
     }
  
  EventHandler<ActionEvent> myFilter = 
    new EventHandler<ActionEvent>() {
       public void handle(ActionEvent e) {
            System.out.println("\nFilter event "+e.getEventType());
            System.out.println("Source: "+e.getSource());
            System.out.println("Target: "+e.getTarget());
            //if (e.getSource() instanceof FlowPane) { e.consume(); } 
    }};
  
  EventHandler<ActionEvent> myHandler = 
    new EventHandler<ActionEvent>() {
       public void handle(ActionEvent e) {
            System.out.println("\nHandle event "+e.getEventType());
            System.out.println("Source: "+e.getSource());
            System.out.println("Target: "+e.getTarget());
            //if (e.getSource() instanceof FlowPane) { e.consume(); } 
    }};
  
  public void start(Stage primaryStage) throws Exception 
    {   FlowPane root = new FlowPane(); 
        root.addEventFilter(ActionEvent.ACTION, myFilter);
        root.addEventHandler(ActionEvent.ACTION, myHandler); 
        primaryStage.addEventFilter(ActionEvent.ACTION, myFilter);
        primaryStage.addEventHandler(ActionEvent.ACTION, myHandler);
        Label message1 = new Label("Deutschlands älteste Stadt");
        Button button1 = new Button("Augusta Treverorum"); 
        button1.addEventFilter(ActionEvent.ACTION, myFilter);
        button1.setOnAction(myHandler);
        root.getChildren().add(message1);
        root.getChildren().add(button1);        
        FlowPane nested = new FlowPane();
        nested.addEventFilter(ActionEvent.ACTION, myFilter);
        nested.addEventHandler(ActionEvent.ACTION, myHandler);
        Label message2 = new Label("Porta Nigra"); 
        Button button2 = new Button("Amphitheater");
        button2.addEventFilter(ActionEvent.ACTION, myFilter);
        button2.setOnAction(myHandler);
        nested.getChildren().add(message2);
        nested.getChildren().add(button2);
        root.getChildren().add(nested);
        Scene scene = new Scene(root);
        // with given size: new Scene(root, width, height);
        primaryStage.setTitle("Responding to Clicks");
        primaryStage.setScene(scene);        
        primaryStage.show(); 
    }
  
  public static void main(String[] args){
     launch(args);
   }
  
}
