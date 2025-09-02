// /*
//  * Copyright (c) 2014, Oracle America, Inc.
//  * All rights reserved.
//  *
//  * Redistribution and use in source and binary forms, with or without
//  * modification, are permitted provided that the following conditions are met:
//  *
//  *  * Redistributions of source code must retain the above copyright notice,
//  *    this list of conditions and the following disclaimer.
//  *
//  *  * Redistributions in binary form must reproduce the above copyright
//  *    notice, this list of conditions and the following disclaimer in the
//  *    documentation and/or other materials provided with the distribution.
//  *
//  *  * Neither the name of Oracle nor the names of its contributors may be used
//  *    to endorse or promote products derived from this software without
//  *    specific prior written permission.
//  *
//  * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
//  * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
//  * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
//  * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE
//  * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
//  * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
//  * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
//  * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
//  * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
//  * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF
//  * THE POSSIBILITY OF SUCH DAMAGE.
//  */

// package com.evele;

// import org.openjdk.jmh.annotations.*;
// import org.openjdk.jmh.infra.Blackhole;
// import java.util.concurrent.*;

// @BenchmarkMode(Mode.AverageTime)
// @OutputTimeUnit(TimeUnit.MILLISECONDS)
// @State(Scope.Thread)
// @Warmup(iterations = 5)
// @Measurement(iterations = 15)
// @Fork(1)
// public class MyBenchmark {

//     private static final int SIZE = 1000;
//     private int[][] a;
//     private int[][] b;
//     private ExecutorService pool;

//     @Setup(Level.Trial)
//     public void setUpPool() {
//         int numThreads = Runtime.getRuntime().availableProcessors(); // or any fixed number
//         pool = Executors.newFixedThreadPool(numThreads);
//         //pool = Executors.newVirtualThreadPerTaskExecutor();
//         //pool = Executors.newCachedThreadPool();
//     }

//     @Setup(Level.Invocation)
//     public void setUp() {
//         a = generateMatrix(SIZE, SIZE);
//         b = generateMatrix(SIZE, SIZE);
//     }

//     @Benchmark
//     public void singleThreadedMultiply(Blackhole bh) {
//         try {
//            //int[][] result = Mul_singlethreaded.multiply(a,b);
//         //int[][] result = //Mul_virtual.multiply(a, b, pool);
//         int[][] result = Mul_multi.multiply(a, b, pool);
//         bh.consume(result);
//         }catch(Exception e ) {}
        
//     }


//     @TearDown(Level.Trial)
//     public void tearDownPool() {
//         pool.shutdown();
//     }

//     private int[][] generateMatrix(int rows, int cols) {
//         int[][] matrix = new int[rows][cols];
//         ThreadLocalRandom rand = ThreadLocalRandom.current();
//         for (int i = 0; i < rows; i++) {
//             for (int j = 0; j < cols; j++) {
//                 matrix[i][j] = rand.nextInt(-100, 101);
//             }
//         }
//         return matrix;
//     }


// }