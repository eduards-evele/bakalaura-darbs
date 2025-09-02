package com.evele;

public class Mul_singlethreaded {
    public static int[][] multiply(int[][] a, int[][] b) {
        int res_rows = a.length, res_cols = b[0].length;
        int[][] res = new int[res_rows][res_cols];
        for (int i = 0; i < res_rows; i++) {
            for (int j = 0; j < res_cols; j++) {
                for (int k = 0; k < a[0].length; k++) {
                    res[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return res;
    }
}