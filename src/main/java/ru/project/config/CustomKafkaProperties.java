package ru.project.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "kafka")
public class CustomKafkaProperties {

    private Topic topics;
    private Consumer consumers;
    private FixedRetry fixedRetry;
    private RetryTopics retryTopics;
    private DlqTopic dlqTopic;

    @Data
    public static class Topic {
        private String requestStatus;
        private String requestStatusDlq;
    }

    @Data
    public static class FixedRetry {
        private long interval;
        private int maxAttempts;
    }

    @Data
    public static class Consumer {
        private ConsumerSettings requestStatus;
        private ConsumerSettings requestStatusDlt;
    }

    @Data
    public static class ConsumerSettings {
        private String valueType;
        private String groupId;
        private int listenerConcurrency;
    }

    @Data
    public static class RetryTopics {
        private String topicSuffix;
    }

    @Data
    public static class DlqTopic {
        private String topicSuffix;
    }
}
