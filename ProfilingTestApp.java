import java.util.*;
import java.util.concurrent.*;

public class ProfilingTestApp {

    private static final Random random = new Random();

    public static void main(String[] args) throws Exception {
        System.out.println("Starting Profiling Test App...");

        // Thread pool to simulate real service load
        ExecutorService executor = Executors.newFixedThreadPool(4);

        // Submit CPU-heavy tasks
        for (int i = 0; i < 4; i++) {
            executor.submit(() -> {
                while (true) {
                    cpuIntensiveWork();
                }
            });
        }

        // Submit memory allocation task
        executor.submit(() -> {
            while (true) {
                memoryIntensiveWork();
                sleep(100);
            }
        });

        // Keep main thread alive
        while (true) {
            sleep(1000);
        }
    }

    // 🔥 CPU-heavy method (will show up in profiler)
    private static void cpuIntensiveWork() {
        long result = 0;
        for (int i = 0; i < 1_000_000; i++) {
            result += Math.sqrt(i * random.nextDouble());
        }
    }

    // 🧠 Memory allocation (heap profiling signal)
    private static void memoryIntensiveWork() {
        List<byte[]> junk = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            junk.add(new byte[1024 * 50]); // 50KB allocations
        }
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {}
    }
}