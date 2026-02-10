package ru.project.integration.kafka.consumer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.mock.mockito.MockReset;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.kafka.core.KafkaTemplate;
import ru.project.dto.fromCommonLib.kafka.request.management.ChangeSource;
import ru.project.dto.fromCommonLib.kafka.request.management.ChangedStatusDto;
import ru.project.integration.annotation.ITK;
import ru.project.kafka.consumer.RequestHistoryListener;
import ru.project.mapper.RequestHistoryMapper;
import ru.project.service.RequestHistoryService;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.timeout;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ITK
public class RequestHistoryListenerTest {

    @Autowired
    @Qualifier("kafkaTemplateTest")
    private KafkaTemplate<String, Object> kafkaTemplateTest;

    @SpyBean(reset = MockReset.BEFORE)
    private RequestHistoryListener requestHistoryListener;

    @SpyBean(reset = MockReset.BEFORE)
    private RequestHistoryMapper requestHistoryMapper;

    @MockBean(reset = MockReset.BEFORE)
    private RequestHistoryService requestHistoryService;

    private ArgumentCaptor<ChangedStatusDto> changedStatusDtoCaptor;


    @BeforeEach
    void setUp() {
        changedStatusDtoCaptor = ArgumentCaptor.forClass(ChangedStatusDto.class);
    }

    @Test
    void requestHistoryListen_ValidData() throws Exception {
        var dtoToProduceInKafka = createValidChangedStatusDto();

        kafkaTemplateTest.send("request.status.changed", dtoToProduceInKafka).get();
        verify(requestHistoryListener, timeout(5000).times(1)).listen(changedStatusDtoCaptor.capture());

        ChangedStatusDto receivedDtoFromKafka = changedStatusDtoCaptor.getValue();
        assertEquals(dtoToProduceInKafka, receivedDtoFromKafka);
        verify(requestHistoryService, timeout(5000).times(1)).saveRequestStatusChanged(any());
    }

    @Test
    void requestHistoryListen_WhenIsNotValidData_ValidationException_NullField() throws Exception {
        var dtoToProduceInKafka = createNonValidChangedStatusDto_NullField();

        kafkaTemplateTest.send("request.status.changed", dtoToProduceInKafka).get();
        verify(requestHistoryListener, timeout(5000).times(0)).listen(changedStatusDtoCaptor.capture());
        verify(requestHistoryService, times(0)).saveRequestStatusChanged(any());
    }

    @Test
    void requestHistoryListen_WhenIsNotValidData_EnumConversionException_IncorrectValue() throws Exception {
        var dtoToProduceInKafka = createNonValidChangedStatusDto_IncorrectEnumFieldValue();

        kafkaTemplateTest.send("request.status.changed", dtoToProduceInKafka).get();
        verify(requestHistoryListener, timeout(5000).times(1)).listen(changedStatusDtoCaptor.capture());

        ChangedStatusDto receivedDtoFromKafka = changedStatusDtoCaptor.getValue();
        assertEquals(dtoToProduceInKafka, receivedDtoFromKafka);
        verify(requestHistoryService, timeout(5000).times(0)).saveRequestStatusChanged(any());

    }

    @Test
    void requestHistoryListen_WhenIsNotValidData_EnumConversionException_EmptyValue() throws Exception {
        var dtoToProduceInKafka = createNonValidChangedStatusDto_EmptyEnumFieldValue();

        kafkaTemplateTest.send("request.status.changed", dtoToProduceInKafka).get();
        verify(requestHistoryListener, timeout(5000).times(0)).listen(changedStatusDtoCaptor.capture());
        verify(requestHistoryService, timeout(5000).times(0)).saveRequestStatusChanged(any());
    }

    public ChangedStatusDto createValidChangedStatusDto() {
        return ChangedStatusDto.builder()
                .requestId(UUID.randomUUID())
                .statusCode("REQUEST_WORKER_NEW")
                .statusName("Новая у сотрудника")
                .changeService("SLKK")
                .changeSource(ChangeSource.USER)
                .changeDatetime(LocalDateTime.of(2025, 8, 5, 14, 25).toInstant(ZoneOffset.UTC))
                .idempotencyKey(UUID.fromString("7f153fb6-a0fb-4b81-98d2-5c903ca1b823"))
                .build();
    }

    public ChangedStatusDto createNonValidChangedStatusDto_NullField() {
        return ChangedStatusDto.builder()
                .requestId(UUID.randomUUID())
                .statusCode("REQUEST_WORKER_NEW")
                .changeService("SLKK")
                .changeSource(ChangeSource.USER)
                .changeDatetime(LocalDateTime.of(2025, 8, 5, 14, 25).toInstant(ZoneOffset.UTC))
                .idempotencyKey(UUID.fromString("7f153fb6-a0fb-4b81-98d2-5c903ca1b823"))
                .build();
    }

    public ChangedStatusDto createNonValidChangedStatusDto_IncorrectEnumFieldValue() {
        return ChangedStatusDto.builder()
                .requestId(UUID.randomUUID())
                .statusCode("REQUEST_WORKER_NEWS")
                .statusName("Новая у сотрудника")
                .changeService("SLKK")
                .changeSource(ChangeSource.USER)
                .changeDatetime(LocalDateTime.of(2025, 8, 5, 14, 25).toInstant(ZoneOffset.UTC))
                .idempotencyKey(UUID.fromString("7f153fb6-a0fb-4b81-98d2-5c903ca1b823"))
                .build();
    }

    public ChangedStatusDto createNonValidChangedStatusDto_EmptyEnumFieldValue() {
        return ChangedStatusDto.builder()
                .requestId(UUID.randomUUID())
                .statusCode(" ")
                .statusName("Новая у сотрудника")
                .changeService("SLKK")
                .changeSource(ChangeSource.USER)
                .changeDatetime(LocalDateTime.of(2025, 8, 5, 14, 25).toInstant(ZoneOffset.UTC))
                .idempotencyKey(UUID.fromString("7f153fb6-a0fb-4b81-98d2-5c903ca1b823"))
                .build();
    }
}
