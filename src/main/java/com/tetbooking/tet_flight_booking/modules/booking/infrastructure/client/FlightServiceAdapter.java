package com.tetbooking.tet_flight_booking.modules.booking.infrastructure.client;

import com.tetbooking.tet_flight_booking.modules.booking.application.port.FlightPort;
import org.springframework.stereotype.Component;

@Component
public class FlightServiceAdapter implements FlightPort {

  // private final FlightRepository flightRepository; // Tiêm repository của module flight vào

  @Override
  public boolean isAvailable(Long flightId) {
    // LUỒNG ĐI:
    // 1. Dùng flightId để tìm chuyến bay trong DB (thông qua module flight)
    // 2. Kiểm tra xem số ghế trống (availableSeats) có > 0 không

    // Demo tạm thời để code chạy:
    return true;
  }
}
