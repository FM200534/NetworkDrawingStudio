package p1.project.util;

/*
 ============================================
             FILE UTILS
 ============================================

 Tworzy plik
 z aktualnym czasem.

 images/

↓

20250616_142500.png

 EGZAMIN:

 ✔ zapisywanie obrazów

 ✔ tworzenie katalogu

 ✔ timestamp

 ============================================
 */

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileUtils {

    /*
 Tworzy katalog images,
 jeżeli nie istnieje.

 Następnie tworzy
 nazwę z datą.

 Dzięki temu każdy plik
 ma unikalną nazwę.
 */

    public static File createImageFile() {

        File dir = new File("images");

        if (!dir.exists()) {

            dir.mkdir();

        }

        String name =
                new SimpleDateFormat(
                        "yyyyMMdd_HHmmss"
                ).format(new Date());

        return new File(
                dir,
                name + ".png"
        );

    }

}