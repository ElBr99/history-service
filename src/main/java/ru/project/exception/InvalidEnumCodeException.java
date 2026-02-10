package ru.project.exception;

public class InvalidEnumCodeException extends RuntimeException {
  public InvalidEnumCodeException(String message) {
    super(message);
  }
}
