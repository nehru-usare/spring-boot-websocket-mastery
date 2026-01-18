# Verification Guide

This guide explains how to start the platform and verify all features (Authentication, Real-Time Chat, Distributed Events, User Presence) using **Postman**.

## 1. Startup

1.  **Start Infrastructure (Kafka & Redis)**:
    ```bash
    cd realtime-platform/docker
    docker-compose up -d
    ```
    *Verify*: Run `docker ps`. You should see `ws-kafka` and `ws-redis`.

2.  **Start Backend**:
    ```bash
    cd realtime-platform/application
    mvn spring-boot:run
    ```
    *Wait*: Look for `Started RealtimePlatformApplication` in the logs.

---

## 2. Authentication (HTTP)

First, we need to "Log In" to get a JWT.

### **Step 1: Get Token**
*   **Tool**: Postman (HTTP Request)
*   **Method**: `POST`
*   **URL**: `http://localhost:8080/api/auth/login`
*   **Params**: `username` = `alice` (or any name)
*   **Response**:
    ```json
    {
        "token": "eyJhbGciOiJIUzI1NiJ9..."
    }
    ```
*   **Action**: Copy this Token.

---

## 3. Real-Time Chat (WebSocket/STOMP)

Postman now supports WebSocket requests.

### **Step 2: Connect**
*   **Tool**: Postman (New -> WebSocket Request)
*   **Type**: Raw WebSocket
*   **URL**: `ws://localhost:8080/ws`
*   **Click**: "Connect"
*   **Status**: Should show "Connected".

### **Step 3: Authenticate (STOMP CONNECT)**
*   **Message Type**: Text
*   **Content** (Paste exactly this, replacing `<TOKEN>`):
    ```stomp
    CONNECT
    accept-version:1.2,1.1,1.0
    heart-beat:10000,10000
    Authorization:Bearer <YOUR_JWT_TOKEN_HERE>

    \u0000
    ```
    *(Note: The null byte `\u0000` is critical. If Postman doesn't send it, you might need to enable "Binary" or use a specialized STOMP tool. If Postman fails, use the HTML client below).*

### **Step 4: Subscribe**
*   **Content**:
    ```stomp
    SUBSCRIBE
    id:sub-0
    destination:/topic/public

    \u0000
    ```
*   **Check Logs**: Application log should say `User Online: alice`.

### **Step 5: Send Message**
*   **Content**:
    ```stomp
    SEND
    destination:/app/chat.sendMessage
    content-type:application/json

    {"sender":"alice","content":"Hello World","type":"CHAT"}
    \u0000
    ```

### **Step 6: Receive Message**
*   In the "Messages" pane of Postman, you should see a response frame:
    ```stomp
    MESSAGE
    destination:/topic/public
    ...
    {"sender":"alice","content":"Hello World"...}
    ```

---

## 4. Troubleshooting
If Raw STOMP in Postman is difficult (due to the null byte formatting), verify using this simple HTML snippet.

Save as `test-client.html` and open in Browser:

```html
<!DOCTYPE html>
<html>
<head>
    <title>WS Tester</title>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/sockjs-client/1.5.1/sockjs.min.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/stomp.js/2.3.3/stomp.min.js"></script>
</head>
<body>
    <button onclick="connect()">Connect</button>
    <button onclick="send()">Send</button>
    <div id="status">Disconnected</div>
    <ul id="messages"></ul>

    <script>
        var stompClient = null;
        var jwt = "PASTE_YOUR_TOKEN_HERE"; 

        function connect() {
            var socket = new SockJS('http://localhost:8080/ws');
            stompClient = Stomp.over(socket);
            stompClient.connect({'Authorization': 'Bearer ' + jwt}, function (frame) {
                document.getElementById("status").innerText = "Connected: " + frame;
                stompClient.subscribe('/topic/public', function (message) {
                    var li = document.createElement("li");
                    li.innerText = message.body;
                    document.getElementById("messages").appendChild(li);
                });
            });
        }

        function send() {
            stompClient.send("/app/chat.sendMessage", {}, JSON.stringify({'sender': 'alice', 'content': 'Hello', 'type': 'CHAT'}));
        }
    </script>
</body>
</html>
```
