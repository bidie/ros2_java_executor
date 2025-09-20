package org.ros2.javaexecutor;

/**
 * CallbackEntity represents a work item that the executor can schedule.
 * nextReadyTimeNs() should return the next time (in ns since epoch of RosClock)
 * when the entity is expected to be ready. Return Long.MAX_VALUE if it has no
 * scheduled readiness (e.g., waiting for middleware event only).
 */
public interface CallbackEntity {
    /**
     * Next ready time in nanoseconds, using RosClock's time base.
     */
    long nextReadyTimeNs();

    /**
     * Execute the callback. Implementations must be resilient and fast.
     */
    void execute();
}
