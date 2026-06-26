package p1.project.server;

/*
 ============================================
             CLIENT THREAD
 ============================================

 Jeden klient = jeden ClientThread.

 Zadanie:

 ✔ odbiera dane od klienta

 ✔ zamienia String -> Dot

 ✔ przekazuje do broadcast()

 Bardzo częsty schemat egzaminacyjny.

 ============================================
 */

import p1.project.model.Dot;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientThread extends Thread{

    private final Socket socket;

    private final Server server;

    private BufferedReader reader;

    private PrintWriter writer;

    public ClientThread(Socket socket, Server server) throws IOException {
        this.socket = socket;
        this.server = server;

        reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        writer = new PrintWriter(socket.getOutputStream(), true);
    }

    /*
 Pętla odbierająca dane od klienta.

 readLine()

↓

fromMessage()

↓

broadcast()

 */

    @Override
    public void run() {

        try {

            while (true) {

                String line = reader.readLine();

                if (line == null)
                    break;

                Dot dot = Dot.fromMessage(line);

                server.broadcast(dot);

            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            server.removeClient(this);

        }

    }
    public void send(Dot dot) {
        writer.println(dot.toMessage());
    }

    private void close() {
        try {
            reader.close();
            writer.close();
            socket.close();
        } catch (IOException e){
            e.printStackTrace();
        }
        server.removeClient(this);
    }
}

