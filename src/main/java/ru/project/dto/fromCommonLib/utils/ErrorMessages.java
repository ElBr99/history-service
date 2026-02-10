package ru.project.dto.fromCommonLib.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ErrorMessages {
    public static final String REQUEST_VALIDATION_ERROR = "Ошибка валидации запроса: ";
    public static final String INVALID_PARAMETER_VALUE_ERROR = "Неверное значение параметра: ";
    public static final String MISSING_PARAMETER_ERROR = "Отсутствует значение параметра: ";
}
