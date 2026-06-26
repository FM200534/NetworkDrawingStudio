package p1.project.server;

public class ServerMain {

    public static void main(String[] args)
            throws Exception {

        DatabaseManager db =
                new DatabaseManager();

        Server server =
                new Server(
                        5000,
                        db
                );

        server.start();

    }

}
/* DatabaseManager db =
        new DatabaseManager();

Server server =
        new Server(
                5000,
                db
        );

server.start(); */