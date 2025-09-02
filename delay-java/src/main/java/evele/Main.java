package evele;

import java.lang.classfile.instruction.StackInstruction;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Testi tiks uzsakti pec 30 sekundem");
        System.out.println("Pavedienu tips: " + args[1]);
        Thread.sleep(30000);
        final int N = Integer.parseInt(args[0]);
        String threadType = args[1];

        ExecutorService pool = getThreadPool(threadType);
        for(int i = 0; i < 100; i++) {
            ArrayList<Callable<Double>> tasks = new ArrayList<Callable<Double>>();
            for(int j = 0; j < N; j++) {
                tasks.add(()-> {
                    double x = Math.random() * 10;

                    try {
                        Thread.sleep(100);
                    } catch (Exception e) {}
                    return x;
                });
            }
            pool.invokeAll(tasks);
        }
        long sum = 0;
        System.out.println("Iesildisana ir pabeigta");
        for(int i = 0; i < 400; i++) {

            ArrayList<Callable<Double>> tasks = new ArrayList<Callable<Double>>();
            for(int j = 0; j < N; j++) {
                tasks.add(()-> {
                    double x = Math.random() * 10;

                    try {
                        Thread.sleep(100);
                    } catch (Exception e) {}
                    return x;
                });
            }
            long start = System.nanoTime();
            pool.invokeAll(tasks);
            long end = System.nanoTime();
            sum += (end - start) / 1000000;
        }
        System.out.println("Uzdevumi (" + N + ") pabeigti  " + sum/400.0 + " ms");
        

        pool.shutdown();
    }
    public static ExecutorService getThreadPool(String threadType) {
        switch (threadType) {
            case "fixed": {
                return Executors.newFixedThreadPool(8);
            }
            case "cached": {
                return Executors.newCachedThreadPool();
            }
            case "virtual" : {
                return Executors.newVirtualThreadPerTaskExecutor();
            }
            default: {
                return Executors.newSingleThreadExecutor();
            }
        }
    }
}