package p1.project.util;

/*
 ============================================
             BLUR TIMER
 ============================================

 Prosty stoper.

 start()

↓

algorytm

↓

stop()

↓

czas w ms

 EGZAMIN:

 zapis czasu do SQLite.

 ============================================
 */

public class BlurTimer {

    private long start;

    public void start(){

        start=System.currentTimeMillis();

    }

    public long stop(){

        return System.currentTimeMillis()-start;

    }

}