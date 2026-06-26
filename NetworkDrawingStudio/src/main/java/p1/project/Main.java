package p1.project;

import p1.project.model.Dot;
import p1.project.server.DatabaseManager;

public class Main {

    public static void main(String[] args)
            throws Exception {

        DatabaseManager db =
                new DatabaseManager();

        db.saveDot(
                new Dot(
                        100,
                        200,
                        "RED",
                        50
                )
        );

        db.saveDot(
                new Dot(
                        300,
                        400,
                        "BLUE",
                        20
                )
        );

        System.out.println(
                db.getSavedDots()
        );
    }

}