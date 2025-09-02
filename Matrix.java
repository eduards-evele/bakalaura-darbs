import java.util.concurrent.*;
import java.util.*;

public class Matrix {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Testi tiks uzsakti pec 30 sekundem");
        System.out.println("Pavedienu tips: " + args[1]);
        Thread.sleep(30000);
        final int N = Integer.parseInt(args[0]); //Matricas izmērs
        String threadType = args[1]; 


        ExecutorService pool = getThreadPool(threadType);
        for(int x = 0; x < 100; x++) {
            int[][] a = generateMatrix(N, N);
            int[][] b = generateMatrix(N, N);
            int res_rows = a.length, res_cols = b[0].length;
            int[][] res = new int[res_rows][res_cols];
            ArrayList<Callable<Integer[]>> tasks = new ArrayList<Callable<Integer[]>>();
            for (int i = 0; i < res_rows; i++) {
                final int row = i;
                Integer[] resultRow = new Integer[res_cols];
                if(threadType == "single") {
                    for (int j = 0; j < res_cols; j++) {
                        for (int k = 0; k < a[0].length; k++) {
                            resultRow[j] += a[row][k] * b[k][j];
                        }
                    }
                }
                else {
                    tasks.add(() -> {
                        for (int j = 0; j < res_cols; j++) {
                            for (int k = 0; k < a[0].length; k++) {
                                resultRow[j] += a[row][k] * b[k][j];
                            }
                        }
                        return resultRow;
                    });
                }
            }

            pool.invokeAll(tasks);
        }
        long sum = 0;
        System.out.println("Iesildisana ir pabeigta");
        for(int x = 0; x < 400; x++) {
            int[][] a = generateMatrix(N, N);
            int[][] b = generateMatrix(N, N);
            int res_rows = a.length, res_cols = b[0].length;
            int[][] res = new int[res_rows][res_cols];
            ArrayList<Callable<Integer[]>> tasks = new ArrayList<Callable<Integer[]>>();
            for (int i = 0; i < res_rows; i++) {
                final int row = i;
                Integer[] resultRow = new Integer[res_cols];
                if(threadType == "single") {
                    for (int j = 0; j < res_cols; j++) {
                        for (int k = 0; k < a[0].length; k++) {
                            resultRow[j] += a[row][k] * b[k][j];
                        }
                    }
                }
                else {
                    tasks.add(() -> {
                        for (int j = 0; j < res_cols; j++) {
                            for (int k = 0; k < a[0].length; k++) {
                                resultRow[j] += a[row][k] * b[k][j];
                            }
                        }
                        return resultRow;
                    });
                }
            }
            pool.invokeAll(tasks);
            long start = System.nanoTime();
            pool.invokeAll(tasks);
            long end = System.nanoTime();
            sum += (end - start) / 1000000;
        }
        System.out.println("Uzdevumi (" + N + ") pabeigti  " + sum/400.0 + " ms");
        

        pool.shutdown();
    }
    //Pavedienu tipa izvēle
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
    //Matricu ģenerēšanas metode
    private static int[][] generateMatrix(int rows, int cols) {
        int[][] matrix = new int[rows][cols];
        ThreadLocalRandom rand = ThreadLocalRandom.current();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = rand.nextInt(-100, 101);
            }
        }
        return matrix;
    }
}