# 06 - WebSocket Security

## The Challenge
Securing WebSockets is harder than REST.
- **Cookies**: Work for the HTTP handshake, but cross-domain (CORS) is tricky.
- **Headers**: Standard WebSocket API (`new WebSocket()`) **CANNOT** send custom headers.

## The Solution: STOMP Authentication
Since we use STOMP, we can send the token inside the **STOMP Frame**, not the HTTP Request.

### The Flow
1.  **Client**: `stompClient.connect({ 'Authorization': 'Bearer <token>' }, callback)`.
2.  **Server**: `WebSocketAuthInterceptor` intercepts the `CONNECT` frame.
3.  **Validation**:
    - Extract `NativeHeaders`.
    - Validate JWT.
    - `accessor.setUser(principal)`.

## Why `accessor.setUser()`?
By setting the user here, Spring Security populates `Principal` for all subsequent frames.
- `@MessageMapping` methods can now use `Principal principal` to know who sent the message.
- We can block users from subscribing to topics they don't own (e.g., `/user/queue/errors`).
