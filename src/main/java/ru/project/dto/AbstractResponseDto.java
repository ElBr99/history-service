package ru.project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import ru.project.reference.ResponseStatus;

import java.time.Instant;

@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AbstractResponseDto {
    private ResponseStatus code;
    private String message;
    private Instant dateTime;
    private boolean showData;
}
