package p1.project.templates;

/*
==========================
        THREAD
==========================

Thread t =
new Thread(()->{

});

t.start();

*/


/*
==========================
     EXECUTOR SERVICE
==========================

ExecutorService executor =
Executors.newFixedThreadPool(
Runtime.getRuntime()
.availableProcessors()
);

executor.submit(()->{

});

executor.shutdown();

*/


/*
==========================
        FUTURE
==========================

Callable<Integer> task=()->10;

Future<Integer> future=
executor.submit(task);

future.get();

*/

public class ThreadTemplates {
}