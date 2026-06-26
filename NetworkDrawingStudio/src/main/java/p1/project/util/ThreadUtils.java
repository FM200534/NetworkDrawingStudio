package p1.project.util;

/*
 ============================================
            THREAD UTILS
 ============================================

 Zwraca liczbę rdzeni procesora.

 Najczęściej:

 Runtime

↓

availableProcessors()

 EGZAMIN:

 liczba wątków = liczba rdzeni

 ============================================
 */

public class ThreadUtils {

    public static int cores() {

        return Runtime
                .getRuntime()
                .availableProcessors();

    }

}
/*ExecutorService executor =
        Executors.newFixedThreadPool(
                Runtime.getRuntime()
                        .availableProcessors()
        );

for (...) {

    executor.submit(
            new BlurWorker(...)
    );

}

executor.shutdown();

executor.awaitTermination(
        Long.MAX_VALUE,
        TimeUnit.MILLISECONDS
);*/