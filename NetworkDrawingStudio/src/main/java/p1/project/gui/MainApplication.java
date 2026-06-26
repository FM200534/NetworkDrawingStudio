package p1.project.gui;

/*
 ============================================
            MAIN APPLICATION
 ============================================

 Główna klasa JavaFX.

 Zadania:

 ✔ ładuje plik FXML

 ✔ tworzy okno

 ✔ uruchamia aplikację

 EGZAMIN:

 praktycznie nigdy nie trzeba jej zmieniać.

 Najczęściej kopiowana 1:1.

 ============================================
 */

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/p1/project/app-view.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setScene(scene);
        stage.setTitle("Network Drawing Studio");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}