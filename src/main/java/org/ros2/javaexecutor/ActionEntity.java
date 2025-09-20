package org.ros2.javaexecutor;

/**
 * ActionEntity placeholder for action server/client lifecycle handling.
 * Implement goal management, cancellation, and feedback streaming here.
 */
public class ActionEntity implements CallbackEntity {
    @Override
    public long nextReadyTimeNs() {
        return Long.MAX_VALUE;
    }

    @Override
    public void execute() {
        // no-op
    }
}
