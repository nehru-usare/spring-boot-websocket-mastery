# 07 - Kafka Fundamentals

## Why Kafka?
Kafka is a **Distributed Streaming Platform**. Unlike RabbitMQ (which is a queue), Kafka is a **Log**.
- **Durability**: Messages are written to disk and replicated.
- **Replayability**: Consumers track their own "offset". You can re-process yesterday's data.
- **Scalability**: Topics are split into **Partitions**.

## Core Concepts
### Topic
A logical stream of records (e.g., `chat.message.sent`).

### Partition
The unit of parallelism.
- Topic `chat.message.sent` has 3 partitions (P0, P1, P2).
- Messages with the same **Key** (e.g., `roomId`) always go to the same Partition. This guarantees order within that key.

### Consumer Group
A set of consumers working together.
- If we have 3 partitions and 3 consumers in Group A, each gets 1 partition.
- If we have 3 partitions and 1 consumer, it gets all 3.

## Configuration (KRaft)
We run Kafka in **KRaft** mode (without Zookeeper).
- Listeners: `PLAINTEXT://:9092`.
- Bootstrap Servers: `localhost:9092`.

## Spring Boot Integration
- **`KafkaTemplate`**: High-level abstraction to send messages.
- **`@KafkaListener`**: Annotation to consume messages.
