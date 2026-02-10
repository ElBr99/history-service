package ru.project.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.project.dto.fromCommonLib.request.management.RequestStatusChangedDto;
import ru.project.service.RequestHistoryService;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("api/requests-history")
@Tag(name = "History API", description = "API для получения истории по изменению атрибутов заявки")
public class RequestHistoryController {

    private final RequestHistoryService requestHistoryService;

    @GetMapping("/{requestId}/statuses")
    @Operation(summary = "Получение истории изменения статусов заявки")
    public ResponseEntity<List<RequestStatusChangedDto>> getRequestStatusHistory(@PathVariable("requestId") String requestId) {
        log.info("Поступил запрос на получение истории изменения статусов заявки с requestId:{}", requestId);
        var response = requestHistoryService.getRequestStatusHistory(UUID.fromString(requestId));
        log.info("Запрос на получение истории статусов заявки успешно обработан");

        return ResponseEntity.ok(response);
    }
}
