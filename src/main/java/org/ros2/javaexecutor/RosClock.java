package org.ros2.javaexecutor;

/**
 * RosClock abstracts time source. For production usage, it should support
 * simulated ROS time (listening to /clock) and wall time fallback.
 */
public interface RosClock {
    /**
     * Return current time in nanoseconds.
     */
    long nowNs();
}
