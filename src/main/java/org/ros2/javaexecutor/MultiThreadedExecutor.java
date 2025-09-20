package org.ros2.javaexecutor;

import org.ros2.rcljava.RCLJava;
import org.ros2.rcljava.node.Node;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * MultiThreadedExecutor uses a bounded queue and thread pool to execute ready entities.
 */
public class MultiThreadedExecutor {
    private final Node node;
    private final RosClock clock;
    private final List<CallbackEntity> entities = new CopyOnWriteArrayList<>();
    private final ThreadPoolExecutor pool;
    private final ExecutorMetrics metrics = new ExecutorMetrics();
    private volatile boolean running = true;
    private final long baseSpinTimeoutMs;

    public MultiThreadedExecutor(Node node, RosClock clock, int threads, int queueCapacity, long baseSpinTimeoutMs) {
        this.node = node;
        this.clock = clock;
        BlockingQueue<Runnable> q = new ArrayBlockingQueue<>(queueCapacity);
        this.pool = new ThreadPoolExecutor(threads, threads, 60, TimeUnit.SECONDS, q, new ThreadPoolExecutor.AbortPolicy());
        this.baseSpinTimeoutMs = baseSpinTimeoutMs;
    }

    public void addEntity(CallbackEntity e) { entities.add(e); }

    public void spin() {
        while (RCLJava.ok() && running) {
            long now = clock.nowNs();
            long nextTimer = Long.MAX_VALUE;
            for (CallbackEntity e : entities) {
                long t = e.nextReadyTimeNs();
                if (t < nextTimer) nextTimer = t;
            }
            long timeoutMs = baseSpinTimeoutMs;
            if (nextTimer != Long.MAX_VALUE) {
                long diff = Math.max(1, (nextTimer - now) / 1_000_000L);
                timeoutMs = Math.min(timeoutMs, diff);
            }

            try {
                RCLJava.spinOnce(node, timeoutMs);
            } catch (Throwable t) {
                t.printStackTrace();
            }

            List<CallbackEntity> ready = new ArrayList<>();
            long nowAfter = clock.nowNs();
            for (CallbackEntity e : entities) {
                if (e.nextReadyTimeNs() <= nowAfter) ready.add(e);
            }

            for (CallbackEntity e : ready) {
                try {
                    pool.execute(new SafeRunnable("entity", e::execute, metrics));
                } catch (RejectedExecutionException rex) {
                    metrics.recordRejected();
                }
            }
        }
        shutdownPool();
    }

    private void shutdownPool() {
        pool.shutdown();
        try {
            pool.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException ex) { }
    }

    public void shutdown() {
        running = false;
    }
}
