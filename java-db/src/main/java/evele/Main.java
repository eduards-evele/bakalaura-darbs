package evele;

import java.sql.*;
import java.util.*;
import java.util.concurrent.*;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
public class Main {
    public static void main(String[] args) throws InterruptedException, SQLException {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/bakalaura_darbs");
        config.setUsername("student");
        config.setPassword("r$*Aq011XDD%A%");
        config.setMaximumPoolSize(200);
        config.setIdleTimeout(30000);  
        ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor();

        HikariDataSource ds = new HikariDataSource(config);
        Connection conn = ds.getConnection();

        double sum = 0;
        for(int i = 0; i < 1; i++) {
            List<Callable<Void>> tasks = new ArrayList<>();
            long start = System.nanoTime();
            for(int j = 0; j < 3000; j++) {

                Statement stmt = conn.createStatement();
                tasks.add(() -> {
                    try {
                        ResultSet rs = stmt.executeQuery("SELECT SLEEP(0.01)");

                        rs.next();
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    return null;
                });
            }

            pool.invokeAll(tasks);
            long end = System.nanoTime();
            sum += (end - start) / 1000000;
        }
        System.out.println((double) sum / 1);
        Thread.sleep(10000);
        pool.shutdown();
    }
}