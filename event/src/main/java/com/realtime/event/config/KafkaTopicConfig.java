package com.realtime.event.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    public static final String TOPIC_CHAT_MESSAGE_SENT = "chat.message.sent";

    @Bean
    public NewTopic chatMessageSentTopic() {
        return TopicBuilder.name(TOPIC_CHAT_MESSAGE_SENT)
                .partitions(3)
                .replicas(1)
                .build();
    }
}
