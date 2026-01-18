# 01 - Real-Time Fundamentals

## The Paradigm Shift

Moving from REST to Real-Time is not just about changing protocols (HTTP to WebSocket); it is about changing the **Interaction Model**.

### Request-Response (Pull)
- **Client Control**: The client decides when to ask for data.
- **Stateless**: Each request is independent.
- **Latency**: High (polling interval + network RTT).
- **Use Case**: Loading a profile, submitting a form, searching.

### Event-Driven (Push)
- **Server Control**: The server decides when to send data.
- **Stateful**: The connection (Session) represents a long-lived context.
- **Latency**: Low (open pipe).
- **Use Case**: Chat, Notifications, Live Dashboard, Multiplayer Gaming.

## Core Architectural Principles

To prevent the "Ball of Mud" anti-pattern common in WebSocket apps, we require strict discipline:

### 1. WebSocket is Transport, Not Logic
**Bad:** Putting database calls inside a WebSocket `@OnMessage` handler.
**Good:** The WebSocket handler parses the message and delegates it to a Service.
**Why:** WebSocket connections are fragile. If logic fails, we shouldn't kill the connection. Scaling logic is different from scaling connections.

### 2. Events are Data, Commands are Intent
- **Command**: `SendMessage(text="Hello")` → "I want to do this." (Can fail, can be rejected).
- **Event**: `MessageSent(id=1, text="Hello")` → "This happened." (Immutable history).

Our system uses **Commands** (via REST or WebSocket upstream) to trigger **Events** (via Kafka downstream).

### 3. Asynchronous by Default
Real-time does not mean "Instant Synchronous". It means "As fast as possible, eventually consistent".
We accept that User A might see a message 5ms before User B.

## Technology Decisions

1. **Spring Boot**: For robust dependency injection and maturity.
2. **STOMP**: To avoid reinventing a framing protocol over raw WebSockets.
3. **Kafka**: To decouple the "Socket Layer" (ephemeral) from the "Business Layer" (durable).
4. **Docker (KRaft)**: To match modern deployment standards (Serverless/Kubernetes friendly).
