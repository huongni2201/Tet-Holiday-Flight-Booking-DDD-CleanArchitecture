package com.tetbooking.tet_flight_booking.modules.booking.application.port;

public interface FlightPort {
  /**
   * Kiểm tra xem chuyến bay còn chỗ trống không
   */
  boolean isAvailable(Long flightId);
}