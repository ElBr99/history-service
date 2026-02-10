package ru.project.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import ru.project.dto.AbstractResponseDto;
import ru.project.dto.ErrorResponseDto;
import ru.project.exception.InternalServiceException;
import ru.project.utils.ApiAnswerConstants;

import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<AbstractResponseDto> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getAllErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .collect(Collectors.joining(", "));

        return ResponseEntity.status(BAD_REQUEST)
                .body(new ErrorResponseDto(message, true));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<AbstractResponseDto> handleGeneralException(Exception ex) {
        log.warn("Внутрення ошибка сервера: ", ex);
        return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                .body(new ErrorResponseDto(ApiAnswerConstants.INTERNAL_SERVER_ERROR + ex.getMessage(), true));
    }

    @ExceptionHandler(InternalServiceException.class)
    public ResponseEntity<AbstractResponseDto> handleInternalServiceException(InternalServiceException ex) {
        log.warn("Внутрення ошибка сервера: ", ex);
        return ResponseEntity.status(INTERNAL_SERVER_ERROR)
                .body(new ErrorResponseDto(ApiAnswerConstants.INTERNAL_SERVER_ERROR + ex.getMessage(), true));
    }
}
