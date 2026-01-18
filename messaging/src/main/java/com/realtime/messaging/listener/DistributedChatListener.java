package com.realtime.messaging.listener;

import com.realtime.common.dto.ChatMessage;
import com.realtime.event.config.KafkaTopicConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DistributedChatListener {

    private final SimpMessagingTemplate messagingTemplate;

    @KafkaListener(topics = KafkaTopicConfig.TOPIC_CHAT_MESSAGE_SENT, groupId = "realtime-platform-group")
    public void listenAndBroadcast(ChatMessage message) {
        log.info("Distributed Listener received: {}", message);
        
        // Broadcast to all connected WebSocket clients on this specific server instance
        messagingTemplate.convertAndSend("/topic/public", message);
    }
}
