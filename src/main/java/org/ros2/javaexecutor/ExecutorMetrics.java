package org.ros2.javaexecutor;

/**
 * Minimal metrics collector. In production, expose Prometheus metrics or integrate
 * with Micrometer/OpenTelemetry.
 */
public class ExecutorMetrics {
    public void recordSuccess(String name, long latencyNs) {
        // stub: record histogram
    }

    public void recordException(String name) {
        // stub: increment counter
    }

    public void recordRejected() {
        // stub: record rejected execution
    }
}
