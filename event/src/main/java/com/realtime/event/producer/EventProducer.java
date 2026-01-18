package com.realtime.event.producer;

import com.realtime.common.dto.ChatMessage;
import com.realtime.event.config.KafkaTopicConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class EventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendChatMessage(ChatMessage message) {
        log.info("Producing message to Kafka: {}", message);
        kafkaTemplate.send(KafkaTopicConfig.TOPIC_CHAT_MESSAGE_SENT, message.getSender(), message);
    }
}
