package ru.project.config;

import com.fasterxml.jackson.core.JsonParseException;
import jakarta.validation.ConstraintViolationException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.retrytopic.DltStrategy;
import org.springframework.kafka.retrytopic.RetryTopicConfiguration;
import org.springframework.kafka.retrytopic.RetryTopicConfigurationBuilder;
import org.springframework.kafka.support.serializer.DeserializationException;
import ru.project.exception.InvalidEnumCodeException;
import ru.project.exception.UnknownEnumCodeException;
import ru.project.exception.ValidatorConfigurationException;

import java.util.List;


@Configuration
@RequiredArgsConstructor
public class KafkaRetryTopicConfig {

    private final CustomKafkaProperties customKafkaProperties;

    @Bean
    public RetryTopicConfiguration retryTopicConfig(KafkaTemplate<String, Object> kafkaTemplate) {

        return RetryTopicConfigurationBuilder
                .newInstance()
                .fixedBackOff(customKafkaProperties.getFixedRetry().getInterval())
                .maxAttempts(customKafkaProperties.getFixedRetry().getMaxAttempts())
                .includeTopic(customKafkaProperties.getTopics().getRequestStatus())
                .retryTopicSuffix(customKafkaProperties.getRetryTopics().getTopicSuffix())
                .dltSuffix(customKafkaProperties.getDlqTopic().getTopicSuffix())
                .concurrency(1)
                .notRetryOn(List.of(InvalidEnumCodeException.class, UnknownEnumCodeException.class, DeserializationException.class, JsonParseException.class, ConstraintViolationException.class, DataIntegrityViolationException.class, NullPointerException.class, ValidatorConfigurationException.class))
                .autoStartDltHandler(false)
                .dltProcessingFailureStrategy(DltStrategy.FAIL_ON_ERROR)
                .create(kafkaTemplate);
    }
}
