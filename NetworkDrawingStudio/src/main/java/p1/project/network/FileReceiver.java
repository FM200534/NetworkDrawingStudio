package p1.project.network;

/*
 ============================================
           FILE RECEIVER
 ============================================

 Odbiera plik z Socket.

 Schemat:

 readLong()

↓

while(size>0)

↓

write()

↓

plik

 EGZAMIN:

 ✔ odbiór PNG

 ✔ odbiór PDF

 ✔ odbiór ZIP

 ============================================
 */

import java.io.*;
import java.net.Socket;

public class FileReceiver {

    /*
 Odbiera plik.

 Najpierw:

 rozmiar

 potem

 bajty

 aż size == 0
 */

    public static void receive(
            Socket socket,
            File output
    ) throws IOException {

        DataInputStream in =
                new DataInputStream(
                        socket.getInputStream()
                );

        FileOutputStream fos =
                new FileOutputStream(output);

        long size = in.readLong();

        byte[] buffer =
                new byte[8192];

        while (size > 0) {

            int read = in.read(
                    buffer,
                    0,
                    (int)Math.min(
                            buffer.length,
                            size
                    )
            );

            fos.write(buffer,0,read);

            size -= read;

        }

        fos.close();

    }

}