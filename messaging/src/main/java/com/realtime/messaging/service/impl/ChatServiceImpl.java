package com.realtime.messaging.service.impl;

import com.realtime.common.dto.ChatMessage;
import com.realtime.event.producer.EventProducer;
import com.realtime.messaging.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final EventProducer eventProducer;

    @Override
    public void processMessage(ChatMessage message) {
        log.info("Processing message from: {}", message.getSender());
        
        // Business Logic: Enrich with server timestamp
        message.setTimestamp(Instant.now());
        
        // Produce to Kafka (Async)
        eventProducer.sendChatMessage(message);
    }
}
