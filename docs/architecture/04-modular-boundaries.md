# 04 - Modular Architecture & Boundaries

## The "Dumb Pipe" Principle

In a robust architecture, the entry point (Controller) should do virtually nothing except:
1.  **Validate** input (basic checks).
2.  **Convert** input (DTO to Domain object).
3.  **Delegate** to handling logic (Service).
4.  **Return** the result (Domain to DTO).

### The Layers

1.  **Transport Layer (WebSocket/STOMP)**
    *   *Responsibility*: Managing connections, sessions, framing.
    *   *Code*: `WebSocketBrokerConfig`, `StompEndpointRegistry`.
    *   *Module*: `websocket`.

2.  **Adapter Layer (Controller)**
    *   *Responsibility*: Mapping STOMP destinations (`/app/chat`) to Java methods.
    *   *Code*: `ChatController`.
    *   *Module*: `messaging`.

3.  **Service Layer (Domain Logic)**
    *   *Responsibility*: Business rules, persistence, external calls (Kafka).
    *   *Code*: `ChatService`.
    *   *Module*: `messaging` (or `domain` if we were stricter).

## Why this Separation?

Imagine we want to send a message via **REST** instead of WebSocket.
- If logic is in `ChatWebSocketController`, we have to duplicate it in `ChatRestController`.
- If logic is in `ChatService`, both controllers just call `service.process(msg)`.

Imagine we want to consume messages from **Kafka**.
- The Kafka Listener is just another adapter. It calls `ChatService`.

This ensures **Protocol Independence**.
