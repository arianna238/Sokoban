package fp26.beispiele.javafx.mvclive;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/* ===================== MAIN ===================== */
public class Minenfeger2026MVC extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Spiel model = new Spiel(25, 20);
        SpielfeldView view = new SpielfeldView(25, 20);
        SpielController controller = new SpielController(model, view);

        Scene scene = new Scene(view.getRoot());
        primaryStage.setTitle("Minenfeger 2026 MVC");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}

/* ===================== MODEL ===================== */
class Spiel {
    // Diese Klasse ist das Modell, d.h. die Datenstruktur zum Verwalten des Spielzustandes
    private Feld[][] felder;
    private int spalten, zeilen;

    public Spiel(int spalten, int zeilen) {
        this.spalten = spalten;
        this.zeilen = zeilen;
        felder = new Feld[spalten][zeilen];
        for (int x = 0; x < spalten; x++)
            for (int y = 0; y < zeilen; y++)
                felder[x][y] = new Feld(x, y);

        berechneBenachbarteBomben();
    }

    public Feld getFeld(int x, int y) {
        return felder[x][y];
    }

    public int getSpalten() {
        return spalten;
    }

    public int getZeilen() {
        return zeilen;
    }

    void berechneBenachbarteBomben() {
        for (int x = 0; x < spalten; x++) {
            for (int y = 0; y < zeilen; y++) {
                int count = 0;
                for (int c = -1; c <= 1; c++) {
                    for (int r = -1; r <= 1; r++) {
                        int nx = x + c;
                        int ny = y + r;
                        if (nx >= 0 && nx < spalten && ny >= 0 && ny < zeilen)
                            if (felder[nx][ny].istBombe()) count++;
                    }
                }
                felder[x][y].setBenachbarteBomben(count);
            }
        }
    }

    boolean aufdecken(int x, int y) {
        Feld feld = felder[x][y];
        if (feld.istAufgedeckt()) return false;
        feld.setAufgedeckt(true);
        if (feld.istBombe()) return true;
        if (feld.getBenachbarteBomben()==0) propagiere(x,y);
        return false;
    }

    void propagiere(int x, int y) {
            for (int c = -1; c <= 1; c++) {
                for (int r = -1; r <= 1; r++) {
                    int nx = x + c;
                    int ny = y + r;
                    if (nx >= 0 && nx < spalten && ny >= 0 && ny < zeilen) {
                        Feld feld = felder[nx][ny];
                        if (!feld.istAufgedeckt()) {
                            feld.setAufgedeckt(true);
                            if (feld.getBenachbarteBomben() == 0) propagiere(nx, ny);
                        }
                    }
                }
            }
    }
}

class Feld {
    private int spalte, zeile; // Position im Spielfeld
    private boolean istBombe;
    private int benachbarteBomben;
    private boolean aufgedeckt = false;

    public Feld(int spalte, int zeile) {
        this.spalte = spalte;
        this.zeile = zeile;
        this.istBombe = Math.random() < 0.08;
    }

    public boolean istBombe() {
        return istBombe;
    }

    public int getBenachbarteBomben() {
        return benachbarteBomben;
    }

    public void setBenachbarteBomben(int n) {
        benachbarteBomben = n;
    }

    public boolean istAufgedeckt() {
        return aufgedeckt;
    }

    public void setAufgedeckt(boolean b) {
        aufgedeckt = b;
    }
}

/* ===================== VIEW ===================== */
class SpielfeldView {
    // Zum Anordnen der Spielfelder im Fenster verwenden wir ein GridPane. Dieser Container
    // ordnet seine Komponenten in einem Gitter an. Jedes Element hat dabei gleich viel Platz.
    private GridPane root = new GridPane();
    private FeldButton[][] buttons;
    private int spalten, zeilen;
    private SpielController controller;

    public SpielfeldView(int spalten, int zeilen) {
        this.spalten = spalten;
        this.zeilen = zeilen;
        buttons = new FeldButton[spalten][zeilen];
        // Die visuellen Elemente, d.h. die Button-Elemente werden in den Szenengraph eingebaut,
        // d.h. in die Gridpane an der entsprechenden Stelle eingefügt.
        for (int x = 0; x < spalten; x++) {
            for (int y = 0; y < zeilen; y++) {
                FeldButton btn = new FeldButton();
                buttons[x][y] = btn;
                root.add(btn, x, y);
            }
        }
    }

    public void setController(SpielController controller) {
        this.controller = controller;
        for (int x = 0; x < spalten; x++) {
            for (int y = 0; y < zeilen; y++) {
                FeldButton btn = buttons[x][y];
                int fx = x, fy = y;
                //btn.setOnAction(e -> controller.handleClick(fx, fy));
                btn.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent actionEvent) {
                        controller.handleClick(fx, fy);
                    }
                });
            }
        }
    }

    public void updateField(int x, int y, String text, String style) {
        buttons[x][y].setText(text);
        buttons[x][y].setStyle(style);
        buttons[x][y].setDisable(true);
    }

    public GridPane getRoot() {
        return root;
    }
}

class FeldButton extends Button {
    public FeldButton() {
        setPrefSize(36, 18);
    }
}

/* ===================== CONTROLLER ===================== */
class SpielController {
    private Spiel model;
    private SpielfeldView view;
    private boolean offeneKarten = false;

    public SpielController(Spiel model, SpielfeldView view) {
        this.model = model;
        this.view = view;
        view.setController(this);
        if (offeneKarten) updateView();
    }

    public void handleClick(int x, int y) {
        boolean verloren = model.aufdecken(x,y);
        updateView();
        if (verloren) System.out.println("Leider verloren");
    }

    private void updateView() {
        for (int x = 0; x < model.getSpalten(); x++) {
            for (int y = 0; y < model.getZeilen(); y++) {
                Feld f = model.getFeld(x, y);
                if (f.istAufgedeckt() || offeneKarten) {
                    if (f.istBombe()) view.updateField(x, y, "B", "-fx-background-color: red");
                    else view.updateField(x, y, String.valueOf(f.getBenachbarteBomben()), "-fx-background-color: green");
                }
            }
        }
    }
}