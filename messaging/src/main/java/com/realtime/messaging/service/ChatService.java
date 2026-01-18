package com.realtime.messaging.service;

import com.realtime.common.dto.ChatMessage;

public interface ChatService {
    
    /**
     * Process a new incoming chat message.
     * Uses EventProducer to send to Kafka asynchronously.
     * 
     * @param message The raw message from the client.
     */
    void processMessage(ChatMessage message);
}
