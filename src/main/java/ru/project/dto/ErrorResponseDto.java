package ru.project.dto;

import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import ru.project.reference.ResponseStatus;

import java.time.Instant;

@SuperBuilder
@NoArgsConstructor
public class ErrorResponseDto extends AbstractResponseDto {
    public ErrorResponseDto(String message, boolean showData) {
        super(ResponseStatus.ERROR, message, Instant.now(), showData);
    }
}
