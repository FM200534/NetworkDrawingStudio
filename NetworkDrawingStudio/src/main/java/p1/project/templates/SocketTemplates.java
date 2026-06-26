package p1.project.templates;

/*
==========================
      SOCKET CLIENT
==========================

Socket socket =
        new Socket("localhost",5000);

BufferedReader reader =
        new BufferedReader(
                new InputStreamReader(
                        socket.getInputStream()
                )
        );

PrintWriter writer =
        new PrintWriter(
                socket.getOutputStream(),
                true
        );

writer.println("Hello");

String line =
        reader.readLine();

*/


/*
==========================
      SERVER SOCKET
==========================

ServerSocket server =
        new ServerSocket(5000);

Socket client =
        server.accept();

*/


/*
==========================
      CLIENT THREAD
==========================

while(true){

    String line =
            reader.readLine();

    if(line==null)
        break;

}

*/
public class SocketTemplates {
}