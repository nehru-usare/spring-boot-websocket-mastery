# 09 - User Presence with Redis

## The Need for State
In a WebSocket application, knowing *who* is currently connected is vital for:
1.  **Presence Indicators**: Green dot next to user name.
2.  **Routing**: Determining if a user is online to receive a push notification vs offline (email/push).
3.  **Chat Rooms**: Showing "User A joined the room".

## Why Redis?
Since we are building a distributed system (multiple servers), we cannot store the list of online users in the memory of Server 1. Server 2 needs to know if User A is connected to Server 1.
Redis acts as the shared, ephemeral state store.

## Architecture
1.  **Connect Event**:
    - `WebSocketEventListener` catches `SessionConnectedEvent`.
    - Extracts `Principal` (User).
    - Calls `PresenceService.addUser()`.
    - Redis: `SADD online_users <username>`.
2.  **Disconnect Event**:
    - Catches `SessionDisconnectEvent`.
    - Calls `PresenceService.removeUser()`.
    - Redis: `SREM online_users <username>`.
3.  **Query**:
    - REST API or WS Subscription can ask `PresenceService.getOnlineUsers()`.
    - Redis: `SMEMBERS online_users`.

## Implementation Details
- **`RedisTemplate`**: Spring Data Redis helper.
- **`@EventListener`**: Spring Context events for STOMP lifecycle.
