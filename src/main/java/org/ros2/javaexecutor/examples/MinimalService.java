package org.ros2.javaexecutor.examples;

import org.ros2.javaexecutor.*;
import org.ros2.rcljava.RCLJava;
import org.ros2.rcljava.node.Node;

/**
 * Minimal service example (skeleton). Implement service callback with rcljava directly.
 */
public class MinimalService {
    public static void main(String[] args) {
        RCLJava.rclJavaInit();
        Node node = RCLJava.createNode("minimal_service_example");
        // rcljava service creation goes here (omitted for brevity)
        SystemRosClock clock = new SystemRosClock();
        SingleThreadedExecutor executor = new SingleThreadedExecutor(node, clock, 50);
        executor.spin();
        node.dispose();
        RCLJava.shutdown();
    }
}
