package p1.project.templates;

/*
==========================
      SQLITE CONNECT
==========================

Connection connection =
        DriverManager.getConnection(
                "jdbc:sqlite:test.db"
        );

*/


/*
==========================
      INSERT
==========================

PreparedStatement ps =
connection.prepareStatement(

"""
INSERT INTO dot(
x,
y,
color,
radius
)
VALUES(?,?,?,?)
"""
);

ps.setInt(1,x);
ps.setInt(2,y);
ps.setString(3,color);
ps.setInt(4,radius);

ps.executeUpdate();

*/


/*
==========================
      SELECT
==========================

ResultSet rs =
connection.createStatement()
.executeQuery(
"SELECT * FROM dot"
);

while(rs.next()){

}

*/


/*
==========================
      DELETE
==========================

Statement st =
connection.createStatement();

st.executeUpdate(
"DELETE FROM dot"
);

*/

public class DatabaseTemplates {
}