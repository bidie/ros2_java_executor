package org.ros2.javaexecutor;

/** Configuration for executors. */
public class ExecutorConfig {
    public final int threadPoolSize;
    public final int queueCapacity;
    public final long spinOnceTimeoutMs;
    public final boolean metricsEnabled;

    public ExecutorConfig(int threadPoolSize, int queueCapacity, long spinOnceTimeoutMs, boolean metricsEnabled) {
        this.threadPoolSize = threadPoolSize;
        this.queueCapacity = queueCapacity;
        this.spinOnceTimeoutMs = spinOnceTimeoutMs;
        this.metricsEnabled = metricsEnabled;
    }

    public static ExecutorConfig defaultConfig() {
        return new ExecutorConfig(4, 1000, 50, true);
    }
}
