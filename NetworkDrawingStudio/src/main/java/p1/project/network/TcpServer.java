package p1.project.network;

/*
 ============================================
              TCP SERVER
 ============================================

 Gotowiec serwera TCP.

 Tworzy ServerSocket.

 Potem wystarczy:

 accept()

 new ClientThread()

 ============================================
 */

import java.io.IOException;
import java.net.ServerSocket;

public class TcpServer {

    protected ServerSocket serverSocket;

    public TcpServer(int port)
            throws IOException {

        serverSocket =
                new ServerSocket(port);

    }

}