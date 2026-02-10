package ru.project.exception;

public class ValidatorConfigurationException extends RuntimeException {
    public ValidatorConfigurationException(String message) {
        super(message);
    }

    public ValidatorConfigurationException(String message, Throwable cause) {
        super(message, cause);
    }
}
