package com.tetbooking.tet_flight_booking.modules.booking.domain.model.exception;

public class FlightFullException extends RuntimeException {
  public FlightFullException(String message) {
    super(message);
  }
}
