package org.ros2.javaexecutor;

/**
 * SubscriberEntity is a light wrapper around rcljava subscriptions.
 * In many cases rcljava will dispatch subscription callbacks via spinOnce(),
 * so SubscriberEntity may return Long.MAX_VALUE (relying on middleware) or
 * be used for additional scheduling semantics.
 *
 * This file provides a placeholder for future extension.
 */
public class SubscriberEntity implements CallbackEntity {
    @Override
    public long nextReadyTimeNs() {
        return Long.MAX_VALUE;
    }

    @Override
    public void execute() {
        // no-op; rcljava handles subscription callbacks in spinOnce()
    }
}
