

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.concurrent.*;

public class FileTest {
    public static void main(String[] args) throws InterruptedException {


        final int N = Integer.parseInt(args[0]);
        final String threadType = args[1];
        final String readType = args[2];

        System.out.println("Testi tiks uzsakti pec 30 sekundem");
        System.out.println("Pavedienu tips: " + threadType);
        System.out.println("Lasīšanas veids: " + readType);
        Thread.sleep(20000);

        ExecutorService pool = getThreadPool(threadType);

        for (int i = 0; i < 100; i++) {
            ArrayList<Callable<Double>> tasks = new ArrayList<>();
            for (int j = 0; j < N; j++) {
                tasks.add(() -> {
                    readFile(readType);
                    return 1.0;
                });
            }
            pool.invokeAll(tasks);
        }

        long sum = 0;
        System.out.println("Iesildisana ir pabeigta");

    
        for (int i = 0; i < 400; i++) {
            ArrayList<Callable<Double>> tasks = new ArrayList<>();
            for (int j = 0; j < N; j++) {
                tasks.add(() -> {
                    readFile(readType);
                    return 1.0;
                });
            }
            long start = System.nanoTime();
            pool.invokeAll(tasks);
            long end = System.nanoTime();
            sum += (end - start) / 1_000_000;
        }

        System.out.println("Izpildīti " + N + "uzdevumi " + (sum / 400.0) + " ms");
        pool.shutdown();
    }

    public static void readFile(String mode) {
        if ("buffered".equalsIgnoreCase(mode)) {
            readWithBufferedReader();
        } else if ("async".equalsIgnoreCase(mode)) {
            readWithAsyncChannel();
    }

    public static void readWithBufferedReader() {
        try (BufferedReader reader = new BufferedReader(new FileReader("a.txt"))) {
            while (reader.readLine() != null) {
                
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void readWithAsyncChannel() {
        try (AsynchronousFileChannel channel = AsynchronousFileChannel.open(
                Paths.get("a.txt"),
                StandardOpenOption.READ)) {

            ByteBuffer buffer = ByteBuffer.allocate(65536); 
            long position = 0;
            Future<Integer> result;

            while (true) {
                result = channel.read(buffer, position);
                int bytesRead = result.get(); 
                if (bytesRead <= 0) break;
                position += bytesRead;
                buffer.clear();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ExecutorService getThreadPool(String threadType) {
        switch (threadType) {
            case "fixed":
                return Executors.newFixedThreadPool(8);
            case "cached":
                return Executors.newCachedThreadPool();
            case "virtual":
     
                return Executors.newVirtualThreadPerTaskExecutor();
            default:

                return Executors.newSingleThreadExecutor();
        }
    }
}
