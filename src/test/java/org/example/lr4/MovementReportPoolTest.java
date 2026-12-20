
package org.example.lr4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MovementReportPoolTest {

    @Test
    void shouldClearReportBeforeReturningItToPool() {
        MovementReportPool pool = new MovementReportPool();

        MovementReport report = pool.acquire();

        report.fill(
                "p-001",
                "Ваза",
                "Приход",
                10
        );

        pool.release(report);

        assertNull(report.getArticul());
        assertNull(report.getProductName());
        assertNull(report.getOperation());
        assertEquals(0, report.getQuantity());
        assertNull(report.getCreatedAt());

        MovementReport reusedReport = pool.acquire();

        assertSame(report, reusedReport);
        assertNull(reusedReport.getArticul());
    }
}
