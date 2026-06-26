package p1.project.util;

/*
 ============================================
            THREAD POOL
 ============================================

 Tworzy pulę wątków.

 Domyślnie:

 liczba rdzeni CPU.

 Dzięki temu nie trzeba
 ręcznie tworzyć Thread.

 EGZAMIN:

 ✔ ExecutorService

 ✔ Box Blur

 ✔ Operacje na plikach

 ============================================
 */

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPool {

    public static ExecutorService create(){

        return Executors.newFixedThreadPool(

                Runtime.getRuntime()

                        .availableProcessors()

        );

    }

}