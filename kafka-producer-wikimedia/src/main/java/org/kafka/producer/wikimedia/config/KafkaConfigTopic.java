package org.kafka.producer.wikimedia.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfigTopic {

    @Bean
    public NewTopic topic() {
        return TopicBuilder.name("wikimedia_recentchange").partitions(1)
                .replicas(1).build();
    }
}
