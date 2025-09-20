package org.ros2.javaexecutor;

/**
 * ServiceEntity placeholder. rcljava will normally handle service callbacks
 * during spinOnce(). Use this class when you want the executor to schedule
 * service-related follow-up tasks.
 */
public class ServiceEntity implements CallbackEntity {
    @Override
    public long nextReadyTimeNs() {
        return Long.MAX_VALUE;
    }

    @Override
    public void execute() {
        // no-op
    }
}
