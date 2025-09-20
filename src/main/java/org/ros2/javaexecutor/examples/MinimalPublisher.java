package org.ros2.javaexecutor.examples;

import org.ros2.javaexecutor.*;
import org.ros2.rcljava.RCLJava;
import org.ros2.rcljava.node.Node;
import org.ros2.rcljava.publisher.Publisher;
import std_msgs.msg.String;

/**
 * Minimal example demonstrating timer + publisher with SingleThreadedExecutor.
 */
public class MinimalPublisher {
    public static void main(String[] args) {
        RCLJava.rclJavaInit();
        Node node = RCLJava.createNode("minimal_publisher_java_executor_example");
        Publisher<String> pub = node.<String>createPublisher(String.class, "chatter");

        SystemRosClock clock = new SystemRosClock();
        SingleThreadedExecutor executor = new SingleThreadedExecutor(node, clock, 50);

        TimerEntity timer = new TimerEntity(clock, 500_000_000L, () -> {
            String msg = new String();
            msg.setData("Hello from Java executor");
            pub.publish(msg);
            System.out.println("Published: " + msg.getData());
        }, false, "publisher_timer", new ExecutorMetrics());

        executor.addEntity(timer);

        node.createSubscription(String.class, "chatter", (m) -> {
            System.out.println("Subscriber got message: " + m.getData());
        }, 10);

        executor.spin();

        node.dispose();
        RCLJava.shutdown();
    }
}
