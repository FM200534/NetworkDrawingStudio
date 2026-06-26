package p1.project.network;

/*
 ============================================
              TCP CLIENT
 ============================================

 Uniwersalny klient TCP.

 Tworzy:

 ✔ Socket

 ✔ BufferedReader

 ✔ PrintWriter

 Można po nim dziedziczyć
 przy kolejnych projektach.

 EGZAMIN:

 świetny gotowiec.

 ============================================
 */

import java.io.*;
import java.net.Socket;

public class TcpClient {

    protected Socket socket;

    protected BufferedReader reader;

    protected PrintWriter writer;

    public TcpClient(
            String host,
            int port
    ) throws IOException {

        socket =
                new Socket(host, port);

        reader =
                new BufferedReader(
                        new InputStreamReader(
                                socket.getInputStream()
                        )
                );

        writer =
                new PrintWriter(
                        socket.getOutputStream(),
                        true
                );

    }

}