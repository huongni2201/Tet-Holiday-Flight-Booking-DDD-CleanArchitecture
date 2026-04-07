package com.tetbooking.tet_flight_booking.common.domain.exception;

/**
 * Base for all domain-level failures. Framework-agnostic; carries a stable API error code.
 */
public class BaseException extends RuntimeException {

  private final String errorCode;

  public BaseException(String errorCode, String message) {
    super(message);
    this.errorCode = errorCode;
  }

  public String getErrorCode() {
    return errorCode;
  }
}
