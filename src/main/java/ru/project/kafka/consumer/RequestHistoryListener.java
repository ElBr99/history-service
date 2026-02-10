package ru.project.kafka.consumer;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import ru.project.dto.fromCommonLib.kafka.request.management.ChangedStatusDto;
import ru.project.exception.InvalidEnumCodeException;
import ru.project.exception.UnknownEnumCodeException;
import ru.project.mapper.RequestHistoryMapper;
import ru.project.service.RequestHistoryService;

@Slf4j
@Component
@RequiredArgsConstructor
public class RequestHistoryListener {

    private final RequestHistoryService requestHistoryService;
    private final RequestHistoryMapper requestHistoryMapper;

    @KafkaListener(topics = "#{@customKafkaProperties.topics.requestStatus}",
            containerFactory = "requestStatusChangedKafkaListenerContainerFactory")
    public void listen(@Valid @Payload ChangedStatusDto statusChangedDto) {
        log.info("Поступило сообщение из kafka-брокера на обработку изменённого статуса заявки с ID:{}", statusChangedDto.getRequestId());

        try {
            log.info("Сохранение полученного сообщения с idempotencyKey: {} из kafka-брокера на смену статуса заявки с requestId: {}", statusChangedDto.getIdempotencyKey(), statusChangedDto.getRequestId());
            var requestHistory = requestHistoryMapper.toRequestHistory(statusChangedDto);
            requestHistoryService.saveRequestStatusChanged(requestHistory);
        } catch (InvalidEnumCodeException | UnknownEnumCodeException ex) {
            log.error("Ошибка конвертации полей типа String в Enum");
            throw ex;
        } catch (DataIntegrityViolationException ex) {
            log.error("Ошибка сохранения сообщения в базу данных: нарушение целостности данных");
            throw ex;
        } catch (Exception ex) {
            log.error("Неожиданная ошибка при обработке", ex);
            throw ex;
        }
    }
}
