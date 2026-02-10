package ru.project.dto.fromCommonLib.kafka.request.management;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChangedStatusDto {
    @NotNull(message = "requestId не должен быть пустым")
    private UUID requestId;

    @NotBlank(message = "statusCode не должен быть пустым")
    private String statusCode;

    @NotBlank(message = "statusName не должен быть пустым")
    private String statusName;

    @NotBlank(message = "changeService не должен быть пустым")
    private String changeService;

    @NotNull(message = "changeSource не должен быть пустым")
    private ChangeSource changeSource;

    @NotNull(message = "changeDatetime не должен быть пустым")
    private Instant changeDatetime;

    @NotNull(message = "idempotencyKey не должен быть пустым")
    private UUID idempotencyKey;
}
