package p1.project.threads;

/*
 ============================================
             BLUR WORKER
 ============================================

 Jeden wątek odpowiedzialny
 za fragment obrazu.

 Schemat:

 obraz

↓

podział

↓

BlurWorker

↓

BlurWorker

↓

BlurWorker

↓

połączenie wyników

 EGZAMIN:

 Drugie kolokwium praktycznie 1:1.

 ============================================
 */

import java.awt.image.BufferedImage;

public class BlurWorker extends Thread {

    private final BufferedImage source;

    private final BufferedImage target;

    private final int fromY;

    private final int toY;

    private final int radius;

    public BlurWorker(
            BufferedImage source,
            BufferedImage target,
            int fromY,
            int toY,
            int radius
    ) {

        this.source = source;
        this.target = target;
        this.fromY = fromY;
        this.toY = toY;
        this.radius = radius;

    }

    /*
 Każdy wątek obrabia
 wyłącznie swój fragment obrazu.

 Dzięki temu wiele rdzeni
 pracuje równocześnie.
 */

    @Override
    public void run() {

        /*
         tutaj później box blur
         */

    }

}