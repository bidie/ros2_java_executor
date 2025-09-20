# ROS 2 Java Executor

[![CI](https://github.com/your-username/ros2_java_executor/actions/workflows/ci.yml/badge.svg)](https://github.com/your-username/ros2_java_executor/actions)
[![ROS 2 Humble](https://img.shields.io/badge/ROS2-Humble-blue.svg)](https://docs.ros.org/en/humble/)
[![License](https://img.shields.io/badge/license-Apache--2.0-green.svg)](LICENSE)

## Overview
A unified Java executor for ROS 2 that manages subscriptions, services, actions, and timers in a single executor loop.

## Features
- Handles all callback types (subscriber, service, action, timer)
- Mimics rclcpp and rclpy executor model
- Java-friendly API

## Build & Run
```bash
colcon build
source install/setup.bash
ros2 run ros2_java_executor example_node
```

## License
Apache-2.0
