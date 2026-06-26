package p1.project.model;

/*
 ============================================
                  DOT
 ============================================

 Reprezentuje jedno koło.

 EGZAMIN:

 Bardzo często prowadzący każe zrobić record
 zamieniany na String.

 String

↓

Socket

↓

String

↓

record

 To jest właśnie ta klasa.

 ============================================
 */

public record Dot(

        // współrzędna X
        int x,

        // współrzędna Y
        int y,

        // kolor zapisany jako String
        String color,

        // promień
        int radius

) {

    /*
     Zamienia obiekt na wiadomość sieciową.

     Dot

↓

String

     np.

     100;200;RED;30
     */
    public String toMessage() {

        return x + ";" + y + ";" + color + ";" + radius;

    }

    /*
     Zamienia wiadomość sieciową na obiekt.

     String

↓

Dot

     */
    public static Dot fromMessage(String message) {

        String[] data = message.split(";");

        return new Dot(

                Integer.parseInt(data[0]),

                Integer.parseInt(data[1]),

                data[2],

                Integer.parseInt(data[3])

        );

    }

    /*
     Dzięki temu println(dot)
     wypisze wiadomość sieciową.
     */
    @Override
    public String toString() {

        return toMessage();

    }

}