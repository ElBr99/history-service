package ru.project.dlt;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;


@Slf4j
@Component
@RequiredArgsConstructor
public class DltHandler {

    @KafkaListener(topics = "#{@customKafkaProperties.topics.requestStatusDlq}", containerFactory = "dltKafkaListenerContainerFactory")
    public void processDltMessage(ConsumerRecord<String, byte[]> failedMessage,
                                  @Header(KafkaHeaders.ORIGINAL_TOPIC) String originalTopic,
                                  @Header(KafkaHeaders.EXCEPTION_FQCN) String exceptionClass,
                                  @Header(KafkaHeaders.EXCEPTION_MESSAGE) String exceptionMessage,
                                  @Header(KafkaHeaders.EXCEPTION_CAUSE_FQCN) String exceptionCause) {

        log.error("Сообщение из основного топика: {} попало в DLQ-топик по причине: {}, {}", originalTopic, exceptionMessage, exceptionCause);
        log.error("Сообщение с ошибкой: {}", failedMessage.value());
    }
}
