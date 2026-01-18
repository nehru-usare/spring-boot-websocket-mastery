package com.realtime.messaging.controller;

import com.realtime.common.dto.ChatMessage;
import com.realtime.messaging.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

import java.time.Instant;

@Slf4j
@Controller
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @MessageMapping("/chat.sendMessage")
    // @SendTo is removed because we now reply asynchronously via Kafka -> Listener -> Broker
    public void sendMessage(ChatMessage chatMessage) {
        chatService.processMessage(chatMessage);
    }
}
