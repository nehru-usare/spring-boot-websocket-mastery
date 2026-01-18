# 03 - STOMP Protocol & Messaging Semantics

## Why not just Raw WebSockets?
Raw WebSockets are just a "Pipe". They have no concept of:
- **Routing**: How to send a message to a specific user?
- **Semantics**: Is this a request? A reply? An error?
- **Pub/Sub**: How to broadcast to 1000 users?

If we used raw WebSockets, we would have to invent our own JSON format (e.g., `{ "type": "chat", "to": "user1", ... }`) and write a massive `if/else` block in the handler. This is the **"Ball of Mud"** anti-pattern.

## STOMP (Simple Text Oriented Messaging Protocol)
STOMP adds meaningful specific **FRAMES** on top of the WebSocket connection.

### The Flow
1. **CONNECT**: Client asks to connect (`CONNECT`).
2. **SUBSCRIBE**: Client says "I want to hear about X" (`SUBSCRIBE /topic/messages`).
3. **SEND**: Client says "Here is data for Y" (`SEND /app/chat`).
4. **MESSAGE**: Server delivers data to subscribers (`MESSAGE`).

## Architecture with Spring
Spring Boot provides a sophisticated **Message Broker** abstraction:

```
[Client] 
   | (SEND /app/chat)
   v
[Inbound Channel] --> [ClientInboundChannelInterceptor] (Security Phase 06)
   |
   v
[Annotation Method] ("@MessageMapping")
   |
   | Service Logic
   v
[Broker Channel]
   |
   v
[Simple Broker] (In-Memory for now, Kafka Later)
   |
   v
[Outbound Channel]
   | (MESSAGE /topic/chat)
   v
[Client]
```

## Naming Conventions
- `/app/...`: Application destinations (calls a Controller method).
- `/topic/...`: Public Broadcast destinations (managed by Broker).
- `/queue/...`: User-specific destinations (managed by Broker).
