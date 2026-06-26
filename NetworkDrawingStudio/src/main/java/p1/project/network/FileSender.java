package p1.project.network;

/*
 ============================================
             FILE SENDER
 ============================================

 Wysyła plik przez Socket.

 Schemat:

 długość pliku

↓

bajty

↓

Socket

 EGZAMIN:

 ✔ wysyłanie PNG

 ✔ wysyłanie PDF

 ✔ wysyłanie ZIP

 ✔ wysyłanie dowolnego pliku

 ============================================
 */

import java.io.*;
import java.net.Socket;

import static java.lang.System.out;

public class FileSender {

    /*
 Wysyła:

 1. rozmiar pliku

 2. kolejne bajty

 Odbiorca najpierw czyta long,
 później dokładnie tyle bajtów.
 */

    public static void send(File file, Socket socket)
            throws IOException {

        DataOutputStream out =
                new DataOutputStream(
                        socket.getOutputStream()
                );

        FileInputStream fis =
                new FileInputStream(file);

        out.writeLong(file.length());

        byte[] buffer = new byte[8192];

        int read;

        while ((read = fis.read(buffer)) != -1) {

            out.write(buffer,0,read);

        }

        fis.close();

    }

    out.flush();
}