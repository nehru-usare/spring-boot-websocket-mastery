# 05 - JWT Architecture

## Stateless Authentication

In a distributed real-time system, we cannot rely on **HTTP Sessions** (Cookies/JSESSIONID) because:
1.  **Scaling**: If User A connects to Server 1, Server 2 doesn't know about them without a shared session store (Redis).
2.  **Mobile**: Native apps prefer Tokens over Cookies.
3.  **WebSocket**: The initial handshake is HTTP, but the connection persists. We need a way to validate identity *once* and trust it (or re-validate periodically).

## The JWT Standard (RFC 7519)

We use **JSON Web Tokens** composed of:
1.  **Header**: Algorithm (HS256).
2.  **Payload**: Claims (`sub`=username, `iat`=issued_at, `exp`=expiration).
3.  **Signature**: `HMACSHA256(base64(Header) + "." + base64(Payload), secret)`.

## Security Flow

1.  **Login**: Client POSTs credentials to `/api/auth/login`.
    *   Server validates credentials (DB/LDAP).
    *   Server signs a JWT (`secret key`).
    *   Server returns JWT.
2.  **Access (HTTP)**: Client sends `Authorization: Bearer <token>`.
    *   `JwtAuthenticationFilter` intercepts.
    *   Validates signature.
    *   Sets `SecurityContext`.
3.  **Access (WebSocket)**: (Phase 06)
    *   Client sends token in Handshake mechanism.

## Security Configuration
- **CSRF**: Disabled (Stateless).
- **Session Policy**: STATELESS.
- **Form Login**: Disabled.
- **Public Endpoints**: `/api/auth/**` (Login/Register) and `/ws/**` (Handshake - dealt with later).
