package ru.project.exception;

public class UnknownEnumCodeException extends RuntimeException {
    public UnknownEnumCodeException(String message) {
        super(message);
    }
}
