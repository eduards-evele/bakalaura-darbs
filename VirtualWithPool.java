


import java.util.ArrayList;
import java.util.concurrent.*;
import java.util.Random;
public class VirtualWithPool {
    public static void main(String[] args) throws InterruptedException {
        //Pavediena tipa izvele
        ExecutorService vt_exec = Executors.newVirtualThreadPerTaskExecutor(); //Virtuālie pavedieni
        //ExecutorService pool = Executors.newFixedThreadPool(8); //Platformas pavedieni

        System.out.println("Test tiks uzsakti pec 30 dekundem");
        Thread.sleep(20000);
        int N = Integer.parseInt(args[0]);
        // Warm-up
        for (int i = 0; i < 100; i++) {
            ArrayList<Callable<Double[][]>> tasks = new ArrayList<>();
            for (int j = 0; j < N; j++) {
                tasks.add(() -> {


                    Future<Double[][]> f = pool.submit(()->{
                    Double[][] a = generateMatrix(100,100);
                    Double[][] b = generateMatrix(100,100);
                    return multiplyMatrices(a,b);
                    });
                    return f.get();
                });
            }
            vt_exec.invokeAll(tasks);
        }

        long sum = 0;
        System.out.println("Iesildisana ir pabeigta");


        for (int i = 0; i < 400; i++) {
                ArrayList<Callable<Double[][]>> tasks = new ArrayList<>();
                      for (int j = 0; j < N; j++) {
               tasks.add(() -> {


                    Future<Double[][]> f = pool.submit(()->{
                    Double[][] a = generateMatrix(100,100);
                    Double[][] b = generateMatrix(100,100);
                    return multiplyMatrices(a,b);
                    });
                    return f.get();
                });
            }
           
            long start = System.nanoTime();
            vt_exec.invokeAll(tasks);
            long end = System.nanoTime();
            sum += (end - start) / 1_000_000;
        }

        System.out.println("Izpildīti " + N + " uzdevumi " + (sum / 400.0) + " ms");
        pool.shutdown();
    }
  
    public static Double[][] multiplyMatrices(Double[][] a, Double[][] b) {
        int n = a.length;
        int m = b[0].length;
        int common = b.length;

        Double[][] result = new Double[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int k = 0; k < common; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
    }

        public static Double[][] generateMatrix(int n, int k) {
        Double[][] matrix = new Double[n][k];
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < k; j++) {
                double value = -100 + 200 * random.nextDouble();
                matrix[i][j] = Math.round(value * 100.0) / 100.0; 
            }
        }

        return matrix;
    }
}

