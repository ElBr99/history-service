package ru.project.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.project.dto.fromCommonLib.request.management.RequestStatusChangedDto;
import ru.project.mapper.RequestHistoryMapper;
import ru.project.model.RequestHistory;
import ru.project.repository.RequestHistoryRepository;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class RequestHistoryService {

    private final RequestHistoryRepository requestHistoryRepository;
    private final RequestHistoryMapper requestHistoryMapper;


    @Transactional
    public void saveRequestStatusChanged(RequestHistory requestHistory) {
        if (requestHistoryRepository.existsByIdempotencyKey(requestHistory.getIdempotencyKey())) {
            log.info("Дубликат сообщения: сообщение уже обработано");

        } else {
            log.info("Сохранение изменённого статуса заявки с ID:{}", requestHistory);
            requestHistoryRepository.save(requestHistory);
            log.info("Обновлённый статус заявки успешно сохранён");
        }
    }

    @Transactional(readOnly = true)
    public List<RequestStatusChangedDto> getRequestStatusHistory(UUID requestId) {
        log.info("Поиск истории изменения статусов по заявке с requestId:{}", requestId);
        var requestHistory = requestHistoryRepository.findByRequestIdOrderByChangeDatetimeDesc(requestId);

        return requestHistory.isEmpty() ? List.of() : requestHistoryMapper.toDtoList(requestHistory);
    }
}
