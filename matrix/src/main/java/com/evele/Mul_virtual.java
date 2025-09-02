package com.evele;

import java.util.concurrent.*;

public class Mul_virtual {
    public static int[][] multiply(int[][] a, int[][] b, ExecutorService pool) throws InterruptedException, ExecutionException {
        int resRows = a.length, resCols = b[0].length;
        int[][] res = new int[resRows][resCols];

     
            Future<int[]>[] futures = new Future[resRows];

            for (int i = 0; i < resRows; i++) {
                final int row = i;
                futures[i] = pool.submit(() -> {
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
                res[i] = futures[i].get();
            }
        

        return res;         
    }
}
