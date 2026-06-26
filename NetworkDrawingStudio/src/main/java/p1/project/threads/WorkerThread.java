package p1.project.threads;

/*
 ============================================
             WORKER THREAD
 ============================================

 Abstrakcyjna klasa robocza.

 Jej zadaniem jest:

 ✔ zmierzyć czas działania wątku

 ✔ wywołać właściwą metodę work()

 Dzięki temu każda klasa dziedzicząca
 automatycznie mierzy swój czas pracy.

 EGZAMIN:

 ✔ wielowątkowość

 ✔ pomiar czasu algorytmu

 ✔ box blur

 ✔ przetwarzanie danych

 ============================================
 */

public abstract class WorkerThread extends Thread {

    /*
 run() jest wykonywane po start().

 Tutaj:

 start czasu

 ↓

 work()

 ↓

 koniec czasu

 ↓

 wypisanie wyniku
 */

    @Override
    public final void run() {

        long start = System.currentTimeMillis();

        work();

        long end = System.currentTimeMillis();

        System.out.println(
                getClass().getSimpleName()
                        + " finished in "
                        + (end - start)
                        + " ms"
        );

    }

    /*
 Tutaj umieszczamy właściwy algorytm.

 Przykłady:

 ✔ Box Blur

 ✔ Liczenie

 ✔ Kompresja

 ✔ Analiza obrazu

 ✔ Operacje na plikach
 */

    protected abstract void work();

}