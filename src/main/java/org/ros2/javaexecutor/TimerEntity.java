package org.ros2.javaexecutor;

/**
 * TimerEntity schedules a periodic or one-shot Runnable using a RosClock time base.
 */
public class TimerEntity implements CallbackEntity {
    private final long periodNs;
    private final boolean oneshot;
    private final Runnable callback;
    private long nextCallNs;
    private final RosClock clock;
    private final ExecutorMetrics metrics;
    private final String name;

    public TimerEntity(RosClock clock, long periodNs, Runnable callback, boolean oneshot, String name, ExecutorMetrics metrics) {
        this.clock = clock;
        this.periodNs = periodNs;
        this.callback = callback;
        this.oneshot = oneshot;
        this.name = name;
        this.metrics = metrics;
        this.nextCallNs = clock.nowNs() + periodNs;
    }

    @Override
    public long nextReadyTimeNs() {
        return nextCallNs;
    }

    @Override
    public void execute() {
        new SafeRunnable(name, callback, metrics).run();
        if (!oneshot) {
            // correct drift by recomputing relative to previous schedule
            nextCallNs += periodNs;
            long now = clock.nowNs();
            if (nextCallNs <= now) {
                // if we fell behind, schedule next relative to now
                nextCallNs = now + periodNs;
            }
        } else {
            nextCallNs = Long.MAX_VALUE;
        }
    }
}
