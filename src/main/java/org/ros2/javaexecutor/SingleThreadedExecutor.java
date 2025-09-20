package org.ros2.javaexecutor;

import org.ros2.rcljava.RCLJava;
import org.ros2.rcljava.node.Node;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Single-threaded executor integrates rcljava.spinOnce() with Java-side timer entities.
 */
public class SingleThreadedExecutor {
    private final Node node;
    private final RosClock clock;
    private final List<CallbackEntity> entities = Collections.synchronizedList(new ArrayList<>());
    private final ExecutorMetrics metrics = new ExecutorMetrics();
    private volatile boolean running = false;
    private final long baseSpinTimeoutMs;

    public SingleThreadedExecutor(Node node, RosClock clock, long baseSpinTimeoutMs) {
        this.node = node;
        this.clock = clock;
        this.baseSpinTimeoutMs = baseSpinTimeoutMs;
    }

    public void addEntity(CallbackEntity e) { entities.add(e); }

    public void removeEntity(CallbackEntity e) { entities.remove(e); }

    private long computeNextTimerTimeoutMs() {
        long now = clock.nowNs();
        long next = Long.MAX_VALUE;
        synchronized (entities) {
            for (CallbackEntity e : entities) {
                long t = e.nextReadyTimeNs();
                if (t < next) next = t;
            }
        }
        if (next == Long.MAX_VALUE) return baseSpinTimeoutMs;
        long diffNs = next - now;
        long diffMs = diffNs / 1_000_000L;
        return Math.max(1, Math.min(diffMs, baseSpinTimeoutMs));
    }

    public void spin() {
        running = true;
        while (RCLJava.ok() && running) {
            long timeoutMs = computeNextTimerTimeoutMs();
            try {
                RCLJava.spinOnce(node, timeoutMs);
            } catch (Throwable t) {
                t.printStackTrace();
            }

            List<CallbackEntity> ready = new ArrayList<>();
            long now = clock.nowNs();
            synchronized (entities) {
                for (CallbackEntity e : entities) {
                    if (e.nextReadyTimeNs() <= now) ready.add(e);
                }
            }
            for (CallbackEntity e : ready) {
                try {
                    e.execute();
                } catch (Throwable t) {
                    t.printStackTrace();
                }
            }
        }
    }

    public void shutdown() {
        running = false;
    }
}
