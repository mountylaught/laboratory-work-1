
package org.example.lr4;

public class MovementReportBenchmark {

    private static volatile long result;

    private static final int REPORTS_COUNT = 1000;
    private static final int WARMUP_COUNT = 10;
    private static final int MEASURE_COUNT = 100;

    public static void main(String[] args) {

        for (int i = 0; i < WARMUP_COUNT; i++) {
            generateWithoutPool();
            generateWithPool();
        }

        long withoutPool = measure(false);
        long withPool = measure(true);

        System.out.printf(
                "Без пула: %.3f мс%n",
                withoutPool / 1_000_000.0
        );

        System.out.printf(
                "С пулом: %.3f мс%n",
                withPool / 1_000_000.0
        );

        System.out.printf(
                "Разница: %.3f мс%n",
                (withoutPool - withPool) / 1_000_000.0
        );

        System.out.println("Контрольное значение: " + result);
    }

    private static long measure(boolean usePool) {

        long start = System.nanoTime();

        for (int i = 0; i < MEASURE_COUNT; i++) {
            if (usePool) {
                generateWithPool();
            } else {
                generateWithoutPool();
            }
        }

        long end = System.nanoTime();

        return (end - start) / MEASURE_COUNT;
    }

    private static void generateWithoutPool() {

        for (int i = 0; i < REPORTS_COUNT; i++) {
            MovementReport report = new MovementReport();

            report.fill(
                    "p-" + i,
                    "Товар " + i,
                    "Приход",
                    i + 1
            );

            result += report.getQuantity();
        }
    }

    private static void generateWithPool() {

        MovementReportPool pool = new MovementReportPool();

        for (int i = 0; i < REPORTS_COUNT; i++) {
            MovementReport report = pool.acquire();

            report.fill(
                    "p-" + i,
                    "Товар " + i,
                    "Приход",
                    i + 1
            );

            result += report.getQuantity();

            pool.release(report);
        }
    }
}
