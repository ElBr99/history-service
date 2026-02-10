package ru.project.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import ru.project.dto.fromCommonLib.request.management.ChangeSource;
import ru.project.dto.fromCommonLib.request.management.RequestStatus;
import ru.project.dto.fromCommonLib.request.management.ServiceCode;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity(name = "request_history")
public class RequestHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "history_id", nullable = false, unique = true)
    private UUID id;

    @NotNull
    @Column(name = "request_id", nullable = false)
    private UUID requestId;

    @NotNull
    @Column(name = "status_code", nullable = false)
    @Enumerated(EnumType.STRING)
    private RequestStatus statusCode;

    @NotNull
    @Column(name = "status_name", nullable = false)
    private String statusName;

    @NotNull
    @Column(name = "change_source", nullable = false)
    @Enumerated(EnumType.STRING)
    private ChangeSource changeSource;

    @NotNull
    @Column(name = "change_service", nullable = false)
    @Enumerated(EnumType.STRING)
    private ServiceCode changeService;

    @NotNull
    @Column(name = "change_datetime", nullable = false)
    private Instant changeDatetime;

    @NotNull
    @Column(name = "idempotency_key", nullable = false)
    private String idempotencyKey;
}
