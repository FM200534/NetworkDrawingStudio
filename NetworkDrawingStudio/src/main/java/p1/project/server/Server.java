package p1.project.server;

/*
 ============================================
                 SERVER
 ============================================

 Najważniejsza klasa całego projektu.

 Zadania:

 ✔ nasłuchuje na porcie

 ✔ akceptuje klientów

 ✔ tworzy ClientThread

 ✔ zapisuje dane do SQLite

 ✔ wysyła dane wszystkim klientom

 Schemat:

 ServerSocket

↓

accept()

↓

ClientThread

↓

broadcast()

↓

SQLite

↓

wszyscy klienci

 EGZAMIN:
 praktycznie każde zadanie z sieci.
 ============================================
 */

import p1.project.model.Dot;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Server {

    private final List<ClientThread> clients = new ArrayList<>();

    private final ServerSocket serverSocket;

    private final DatabaseManager databaseManager;

    public Server(int port, DatabaseManager databaseManager) throws IOException {
        serverSocket = new ServerSocket(port);
        this.databaseManager = databaseManager;
    }

    /*
 Uruchamia serwer.

 while(true)

↓

accept()

↓

nowy ClientThread

↓

start()

 Serwer działa cały czas.
 */

    public void start() throws IOException, SQLException {

        System.out.println("Server started.");

        while (true) {

            Socket socket = serverSocket.accept();

            System.out.println("New client connected.");

            ClientThread client =
                    new ClientThread(socket, this);

            clients.add(client);

            for (Dot dot : databaseManager.getSavedDots()) {

                client.send(dot);

            }

            client.start();

        }

    }

    /*
 ============================================
             BROADCAST
 ============================================

 Wysyła wiadomość do wszystkich klientów.

 Najczęściej:

 klient wysyła dane

↓

serwer odbiera

↓

zapis do bazy

↓

wysłanie do wszystkich klientów

 To jest najważniejsza metoda serwera.

 ============================================
 */

    public synchronized void broadcast (Dot dot){

        try {
            databaseManager.saveDot(dot);
        } catch (Exception e) {
            e.printStackTrace();
        }

        for (ClientThread client : clients){
            client.send(dot);
        }
    }

    public synchronized void removeClient(ClientThread client){

        clients.remove(client);

    }
}

