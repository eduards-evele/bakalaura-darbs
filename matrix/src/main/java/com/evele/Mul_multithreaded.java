package com.evele;

import java.util.concurrent.*;

public class Mul_multithreaded {
    public static int[][] multiply(int[][] a, int[][] b) throws InterruptedException, ExecutionException {
        int resRows = a.length, resCols = b[0].length;
        int[][] res = new int[resRows][resCols];
        ExecutorService executor = Executors.newFixedThreadPool(4);
        Future<int[]>[] futures = new Future[resRows];

        for (int i = 0; i < resRows; i++) {
            final int row = i;
            futures[i] = executor.submit(() -> {
                int[] resultRow = new int[resCols];
                for (int j = 0; j < resCols; j++) {
                    for (int k = 0; k < a[0].length; k++) {
                        resultRow[j] += a[row][k] * b[k][j];
                    }
                }
                return resultRow;
            });
        }

        for (int i = 0; i < resRows; i++) {
            res[i] = futures[i].get(); // Retrieve the computed row
        }

        executor.shutdown();
        return res;
    }
}
