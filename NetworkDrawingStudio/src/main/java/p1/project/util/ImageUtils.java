package p1.project.util;

/*
 ============================================
            IMAGE UTILS
 ============================================

 Funkcje pomocnicze
 do BufferedImage.

 copy()

↓

kopia obrazu

 clamp()

↓

pilnuje zakresów pikseli

 EGZAMIN:

 ✔ Box Blur

 ✔ Filtry obrazu

 ✔ Operacje RGB

 ============================================
 */

import java.awt.image.BufferedImage;

public class ImageUtils {

    /*
 Tworzy kopię obrazu.

 Dzięki temu nie modyfikujemy
 oryginału.
 */

    public static BufferedImage copy(
            BufferedImage image
    ) {

        BufferedImage result =
                new BufferedImage(
                        image.getWidth(),
                        image.getHeight(),
                        image.getType()
                );

        result.getGraphics()
                .drawImage(
                        image,
                        0,
                        0,
                        null
                );

        return result;

    }

    /*
 Ogranicza wartość.

 np.

 -5

↓

0

 300

↓

255

 Bardzo przydatne
 przy RGB.
 */

    public static int clamp(

            int value,

            int min,

            int max

    ){

        return Math.max(

                min,

                Math.min(max,value)

        );

    }

}