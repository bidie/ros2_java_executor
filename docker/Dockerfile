FROM ros:humble

RUN apt-get update && apt-get install -y \ 
    openjdk-17-jdk maven python3-colcon-common-extensions \ 
    && rm -rf /var/lib/apt/lists/*

WORKDIR /workspace
COPY . /workspace

RUN colcon build --merge-install
