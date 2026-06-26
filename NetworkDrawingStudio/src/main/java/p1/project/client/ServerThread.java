package p1.project.client;

import p1.project.model.Dot;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.function.Consumer;

/*
 ============================================
             SERVER THREAD (CLIENT)
 ============================================

 Zadanie:
 Odpowiada za komunikację klienta z serwerem.

 Co robi?
 ✔ łączy się z serwerem
 ✔ wysyła wiadomości
 ✔ odbiera wiadomości
 ✔ przekazuje odebrane dane do GUI

 EGZAMIN:
 ✔ chat
 ✔ rysowanie
 ✔ odbieranie współrzędnych
 ✔ odbieranie listy obiektów
 ✔ komunikacja TCP

 Najważniejsze metody:
 send()        -> wysyłanie
 run()         -> odbieranie
 setConsumer() -> przekazanie danych do GUI

 ============================================
 */

public class ServerThread extends Thread {

    // Połączenie z serwerem
    private Socket socket;

    // Odbiór tekstu z serwera
    private BufferedReader reader;

    // Wysyłanie tekstu do serwera
    private PrintWriter writer;

    /*
        Consumer jest funkcją wykonywaną po odebraniu obiektu.

        Tutaj najczęściej przekazujemy dane do GUI.

        np.

        consumer.accept(dot);

        -> drawDot(dot);
     */
    private Consumer<Dot> consumer;

    public ServerThread(String host, int port) throws IOException {

        // Połączenie z serwerem
        socket = new Socket(host, port);

        // Kanał odbioru danych
        reader = new BufferedReader(
                new InputStreamReader(
                        socket.getInputStream()
                )
        );

        // Kanał wysyłania danych
        writer = new PrintWriter(
                socket.getOutputStream(),
                true
        );
    }

    /*
     Ustawia funkcję wykonywaną po odebraniu obiektu.

     Najczęściej:

     Platform.runLater(...)
     drawDot(...)
     list.add(...)
     */
    public void setConsumer(Consumer<Dot> consumer) {

        this.consumer = consumer;
    }

    /*
     Wysyła obiekt do serwera.

     Na egzaminie często wystarczy zmienić
     Dot -> Word -> Message -> ImageInfo
     */
    public void send(Dot dot) {

        writer.println(dot.toMessage());

    }

    /*
     Główna pętla odbierająca dane.

     Schemat bardzo często pojawia się na kolokwiach.

     while(...)
         readLine()
         fromMessage()
         consumer.accept()
     */
    @Override
    public void run() {

        try {

            while (true) {

                // Odczyt wiadomości z serwera
                String line = reader.readLine();

                if (line == null)
                    break;

                // Zamiana String -> Dot
                Dot dot = Dot.fromMessage(line);

                // Przekazanie danych do GUI
                if (consumer != null)
                    consumer.accept(dot);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

}