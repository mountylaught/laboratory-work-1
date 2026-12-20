
package org.example.lr4;

import java.util.ArrayDeque;
import java.util.Queue;

public class MovementReportPool {

    private final Queue<MovementReport> availableReports =
            new ArrayDeque<>();

    public MovementReport acquire() {
        MovementReport report = availableReports.poll();

        if (report == null) {
            report = new MovementReport();
        }

        return report;
    }

    public void release(MovementReport report) {
        if (report == null) {
            throw new IllegalArgumentException("Отчёт не может быть null");
        }

        report.clear();
        availableReports.offer(report);
    }

    public int getAvailableCount() {
        return availableReports.size();
    }
}
