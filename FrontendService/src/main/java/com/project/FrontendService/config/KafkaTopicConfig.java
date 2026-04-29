package com.project.FrontendService.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {
    @Bean
    public NewTopic userJourneyTopic() { return TopicBuilder.name("User-Journey").build(); }
    @Bean
    public NewTopic orderPlacedTopic() { return TopicBuilder.name("order-placed").build(); }
    @Bean
    public NewTopic orderShippedTopic() { return TopicBuilder.name("order-shipped").build(); }
    @Bean
    public NewTopic paymentSuccessTopic() { return TopicBuilder.name("payment-success").build(); }
    @Bean
    public NewTopic paymentFailedTopic() { return TopicBuilder.name("payment-failed").build(); }
    @Bean
    public NewTopic notificationDltTopic() { return TopicBuilder.name("notification-dlt").build(); }
}
