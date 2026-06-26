package p1.project.util;

import java.awt.image.BufferedImage;

public class BoxBlur {

    /*
     ============================================
                  BOX BLUR
     ============================================

     Tutaj znajduje się algorytm
     rozmywania obrazu.

     Schemat:

     BufferedImage

        ↓

     podział na wątki

        ↓

     BlurWorker

        ↓

     połączenie wyników

        ↓

     BufferedImage

     EGZAMIN:
     praktycznie całe drugie kolokwium.

     ============================================
     */

    /*
     Uruchamia algorytm.

     Parametry:

     image  -> obraz wejściowy
     radius -> promień filtra

     Zwraca nowy obraz.
     */
    public static BufferedImage blur(
            BufferedImage image,
            int radius
    ) {

        // Tworzymy kopię obrazu
        BufferedImage copy = ImageUtils.copy(image);

        /*
            Tutaj później będzie:

            - podział obrazu
            - utworzenie BlurWorkerów
            - start()
            - join()

            albo ExecutorService.
         */

        return copy;
    }

}