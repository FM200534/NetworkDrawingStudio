package p1.project.gui;

/*
 ============================================
             MAIN CONTROLLER
 ============================================

 Steruje całym GUI.

 Zadania:

 ✔ obsługuje kliknięcia myszy

 ✔ tworzy obiekty Dot

 ✔ wysyła je do serwera

 ✔ odbiera dane z serwera

 ✔ rysuje na Canvasie

 Schemat:

 MouseClick

 ↓

 Dot

 ↓

 send()

 ↓

 Server

 ↓

 broadcast()

 ↓

 Platform.runLater()

 ↓

 drawDot()

 EGZAMIN:
 praktycznie każde zadanie z GUI.
 ============================================
 */

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Slider;
import javafx.scene.paint.Color;
import p1.project.client.ServerThread;
import p1.project.model.Dot;
import p1.project.util.Constants;

public class MainController {

    @FXML
    private Canvas canvas;

    @FXML
    private ColorPicker colorPicker;

    @FXML
    private Slider radiusSlider;

    private GraphicsContext gc;

    private ServerThread serverThread;

    /*
 Inicjalizacja okna.

 Wykonuje się automatycznie po uruchomieniu.

 Tutaj:

 ✔ pobieramy GraphicsContext

 ✔ łączymy się z serwerem

 ✔ ustawiamy Consumer

 ✔ dodajemy obsługę myszy
 */

    @FXML
    public void initialize() {

        gc = canvas.getGraphicsContext2D();

        try {

            serverThread = new ServerThread(
                    Constants.HOST,
                    Constants.PORT
            );

            serverThread.setConsumer(dot ->
                    Platform.runLater(() ->
                            drawDot(dot)
                    ));

            serverThread.start();

        } catch (Exception e) {
            e.printStackTrace();
        }

        canvas.setOnMouseClicked(event -> {

            Dot dot = new Dot(
                    (int) event.getX(),
                    (int) event.getY(),
                    colorPicker.getValue().toString(),
                    (int) radiusSlider.getValue()
            );

            serverThread.send(dot);

        });
    }

    /*
 Rysuje jedno koło na Canvas.

 Dot

↓

Color

↓

fillOval()

 Można łatwo zamienić
 na Rectangle, Image, Text itd.
 */

    private void drawDot(Dot dot) {

        gc.setFill(Color.valueOf(dot.color()));

        gc.fillOval(
                dot.x() - dot.radius(),
                dot.y() - dot.radius(),
                dot.radius() * 2,
                dot.radius() * 2
        );
    }
}