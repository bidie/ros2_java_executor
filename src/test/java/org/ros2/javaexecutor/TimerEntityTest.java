package org.ros2.javaexecutor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Basic test for TimerEntity scheduling behavior using SystemRosClock.
 */
public class TimerEntityTest {
    @Test
    public void testPeriodicTimerSchedules() throws Exception {
        SystemRosClock clock = new SystemRosClock();
        final int[] cnt = {0};
        TimerEntity t = new TimerEntity(clock, 50_000_000L, () -> cnt[0]++, false, "test_timer", new ExecutorMetrics());
        long start = clock.nowNs();
        // busy-wait until timer fires twice (within a reasonable bound)
        long deadline = start + 500_000_000L;
        while (clock.nowNs() < deadline && cnt[0] < 2) {
            t.nextReadyTimeNs(); // no-op
            if (clock.nowNs() >= t.nextReadyTimeNs()) {
                t.execute();
            }
            Thread.sleep(10);
        }
        assertTrue(cnt[0] >= 2, "Timer should have fired at least twice");
    }
}
