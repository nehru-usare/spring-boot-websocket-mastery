# 02 - WebSocket Fundamentals

## The Protocol (RFC 6455)

WebSocket is a bidirectional, full-duplex protocol that runs over a single TCP connection. It is **NOT** HTTP, but it starts with HTTP.

### 1. The Handshake (The Upgrade)
The client starts by sending a standard HTTP GET request with special headers:

```http
GET /ws-raw HTTP/1.1
Host: localhost:8080
Upgrade: websocket
Connection: Upgrade
Sec-WebSocket-Key: dGhlIHNhbXBsZSBub25jZQ==
Sec-WebSocket-Version: 13
```

If the server accepts, it responds with `101 Switching Protocols`:

```http
HTTP/1.1 101 Switching Protocols
Upgrade: websocket
Connection: Upgrade
Sec-WebSocket-Accept: s3pPLMBiTxaQ9kYGzzhZRbK+xOo=
```

At this point, the HTTP connection is **hijacked** and becomes a raw TCP pipe for WebSocket frames.

### 2. The Frame
Data is exchanged in "frames". A frame can be:
- **Text Frame**: UTF-8 string.
- **Binary Frame**: Raw bytes (images, protobuf).
- **Ping/Pong**: Keep-alive signals.
- **Close**: Graceful termination.

### 3. Spring Boot Abstraction
Spring provides a low-level abstraction over this:

- **`WebSocketHandler`**: Interface to handle the lifecycle.
  - `afterConnectionEstablished(session)`
  - `handleMessage(session, message)`
  - `handleTransportError(session, exception)`
  - `afterConnectionClosed(session, status)`

- **`WebSocketSession`**: Represents the active connection.
  - `sendMessage()`
  - `close()`
  - `getAttributes()` (Session storage)

## Why Raw WebSocket is Hard
While powerful, raw WebSockets lack:
- **Routing**: How do I know if this JSON is a "chat message" or a "friend request"?
- **Metadata**: Who sent this? (Headers are not native to messages).
- **Backpressure**: If the client is slow, the server memory fills up.

This is why we will move to **STOMP** in Phase 03. For now, we build the raw layer to understand the "metal".
