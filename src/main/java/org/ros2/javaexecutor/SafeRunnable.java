package org.ros2.javaexecutor;

/**
 * Wrap a Runnable to capture exceptions and measure runtime.
 * In production, integrate with ExecutorMetrics.
 */
public class SafeRunnable implements Runnable {
    private final Runnable delegate;
    private final String name;
    private final ExecutorMetrics metrics;

    public SafeRunnable(String name, Runnable delegate, ExecutorMetrics metrics) {
        this.delegate = delegate;
        this.name = name;
        this.metrics = metrics;
    }

    @Override
    public void run() {
        long start = System.nanoTime();
        try {
            delegate.run();
            if (metrics != null) metrics.recordSuccess(name, System.nanoTime() - start);
        } catch (Throwable t) {
            if (metrics != null) metrics.recordException(name);
            System.err.println("[SafeRunnable] exception in callback '" + name + "':");
            t.printStackTrace();
        }
    }
}
