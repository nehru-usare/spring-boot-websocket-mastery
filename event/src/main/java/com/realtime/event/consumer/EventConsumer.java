package com.realtime.event.consumer;

import com.realtime.common.dto.ChatMessage;
import com.realtime.event.config.KafkaTopicConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EventConsumer {

    @KafkaListener(topics = KafkaTopicConfig.TOPIC_CHAT_MESSAGE_SENT, groupId = "realtime-platform-group")
    public void consumeChatMessage(ChatMessage message) {
        log.info("Consumed message from Kafka: {}", message);
    }
}
