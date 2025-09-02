package evele

import kotlinx.coroutines.*;
import java.util.concurrent.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main(args: Array<String>) = runBlocking {
    val N = args[0].toInt()
    val dispType = args[1]
    when(dispType) {
        "default" -> println("default")
    }
    println("Testi tiks uzsakti pec 30 sekundem")
    val forkJoinPool = ForkJoinPool(8)

    // Convert it to a CoroutineDispatcher
    val dispatcher = forkJoinPool.asCoroutineDispatcher()
    Thread.sleep(30000L);
    //Iesildisana
    repeat(150) {
        val jobs = List(N) {
            async(dispatcher) {
                delay(100)
            }
        }
        jobs.awaitAll()
    }
    println("Iesildisana ir pabeigta")
    var sum = 0L;
    repeat(400) {


        val jobs = List(N) {
            async(dispatcher) {
                //println(Thread.currentThread())
                delay(100)
            }
        }
        val start = System.nanoTime()
        jobs.awaitAll()

        val end = System.nanoTime()
        sum += (end - start) / 1_000_000L;
    }

    val avg = sum / 400.0;

    println(avg);
}