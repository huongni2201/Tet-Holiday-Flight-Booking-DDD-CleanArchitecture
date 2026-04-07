package com.tetbooking.tet_flight_booking.common.domain.exception;

/** Stable error codes returned to API clients and logged for support. */
public enum ErrorCode {
  SEAT_ALREADY_RESERVED("SEAT_ALREADY_RESERVED"),
  SEAT_NOT_AVAILABLE("SEAT_NOT_AVAILABLE"),
  SEAT_NOT_FOUND("SEAT_NOT_FOUND"),
  BOOKING_NOT_ALLOWED("BOOKING_NOT_ALLOWED"),
  RESERVATION_EXPIRED("RESERVATION_EXPIRED"),
  FLIGHT_NOT_FOUND("FLIGHT_NOT_FOUND"),
  INVALID_FLIGHT_DEPARTURE("INVALID_FLIGHT_DEPARTURE"),
  PAYMENT_FAILED("PAYMENT_FAILED"),
  INVALID_USER_ID("INVALID_USER_ID"),
  INVALID_SEAT_ID("INVALID_SEAT_ID");

  private final String code;

  ErrorCode(String code) {
    this.code = code;
  }

  public String getCode() {
    return code;
  }
}
