package org.ros2.javaexecutor;

/** Simple system clock wrapper using System.nanoTime(). */
public class SystemRosClock implements RosClock {
    @Override
    public long nowNs() {
        return System.nanoTime();
    }
}
