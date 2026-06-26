package p1.project.model;

/*
 ============================================
             WORD ENTRY
 ============================================

 Gotowiec z pierwszego kolokwium.

 Przechowuje:

 ✔ czas odebrania

 ✔ słowo

 Można sortować po word()

 Można wyświetlać w ListView

 ============================================
 */
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public record WordEntry(

        LocalTime time,
        String word

) {

    @Override
    public String toString() {

        return time.format(
                DateTimeFormatter.ofPattern(
                        "HH:mm:ss"
                )
        ) + " " + word;

    }

}

