package p1.project.server;

/*
 ============================================
            DATABASE MANAGER
 ============================================

 Obsługa SQLite.

 Najczęściej kopiowana klasa
 na kolokwiach.

 Zawiera:

 ✔ połączenie z bazą

 ✔ CREATE TABLE

 ✔ INSERT

 ✔ SELECT

 ✔ DELETE

 Typowy schemat:

 connect()

↓

createTable()

↓

save()

↓

load()

 ============================================
 */

import p1.project.model.Dot;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private Connection connection;

    public DatabaseManager() throws SQLException {
        connection = DriverManager.getConnection("jdbc:sqlite:dots.db");

        createTable();

        System.out.println("Connected with data-base successfully");
    }

    private void createTable() throws SQLException {
        String sql =  """
            CREATE TABLE IF NOT EXISTS dot(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                x INTEGER NOT NULL,
                y INTEGER NOT NULL,
                color TEXT NOT NULL,
                radius INTEGER NOT NULL
            )
            """;

        connection.createStatement().execute(sql);
    }

    /*
 INSERT

 Dodaje rekord do bazy.

 PreparedStatement

↓

setInt()

↓

executeUpdate()

 */

    public void saveDot(Dot dot) throws SQLException{
        String sql = """
            INSERT INTO dot(
                x,
                y,
                color,
                radius
            )
            VALUES(?,?,?,?)
            """;

        var ps = connection.prepareStatement(sql);

        ps.setInt(1, dot.x());
        ps.setInt(2, dot.y());
        ps.setString(3, dot.color());
        ps.setInt(4, dot.radius());

        ps.executeUpdate();
    }

    /*
 ============================================
                SELECT
 ============================================

 Odczytuje wszystkie rekordy z bazy.

 Schemat:

 SELECT

 ↓

 ResultSet

 ↓

 Dot

 ↓

 List<Dot>

 EGZAMIN:
 ✔ wysłanie historii klientowi
 ✔ wczytanie danych z bazy
 ✔ odczyt rekordów SQLite
 ============================================
 */
    public List<Dot> getSavedDots() throws SQLException {

        List<Dot> dots = new ArrayList<>();

        ResultSet rs = connection.createStatement().executeQuery(
                "SELECT * FROM dot"
        );

        while (rs.next()) {

            dots.add(

                    new Dot(

                            rs.getInt("x"),

                            rs.getInt("y"),

                            rs.getString("color"),

                            rs.getInt("radius")

                    )

            );

        }

        return dots;

    }

    /*
 DELETE

 Czyści tabelę.

 Przydatne podczas testów.

 */

    public void clearDatabase() throws SQLException {

        Statement statement =
                connection.createStatement();

        statement.executeUpdate(
                "DELETE FROM dot"
        );

    }
    public void saveImage(

            String path,

            int size,

            long delay

    ) throws SQLException{

        PreparedStatement ps=
                connection.prepareStatement(

                        """
                        INSERT INTO image(path,size,delay)
                        VALUES(?,?,?)
                        """
                );

        ps.setString(1,path);

        ps.setInt(2,size);

        ps.setLong(3,delay);

        ps.executeUpdate();

    }

    public Connection getConnection(){

        return connection;

    }

    public void close(){

        try{

            connection.close();

        }catch(Exception e){

            e.printStackTrace();

        }

    }
}
