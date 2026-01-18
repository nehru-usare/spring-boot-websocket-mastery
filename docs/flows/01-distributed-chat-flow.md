# 08 - Distributed Chat Flow

## The Problem with Local Brokers
In Phase 03/04, we used `@SendTo("/topic/public")`. This pushes the message to the **In-Memory Broker** of the *current* server instance.
If User A is on Server 1 and User B is on Server 2, User B will never see the message.

## The Distributed Solution
We use **Kafka** as the bridge between instances.

### The Flow
1.  **Input**: Client sends `SEND /app/chat.sendMessage`.
2.  **Controller**: `ChatController` receives the message.
3.  **Service**: `ChatService` enriches it (Timestamp) and calls `EventProducer`.
4.  **Kafka**: Message is written to `chat.message.sent` topic (Partitioned by Key).
5.  **Listener**: `DistributedChatListener` (on ALL instances) reads the message.
6.  **Broadcast**: Listener calls `SimpMessagingTemplate.convertAndSend("/topic/public", msg)`.
7.  **Output**: All connected clients (on all servers) receive the message.

```mermaid
sequenceDiagram
    participant C as Client
    participant WS as WebSocket Controller
    participant K as Kafka (Topic)
    participant L as Kafka Listener
    participant B as Local Broker

    C->>WS: SEND /app/chat
    WS->>K: Produce Event
    K->>L: Consume Event (Async)
    L->>B: convertAndSend(/topic/public)
    B->>C: MESSAGE /topic/public
```
