package com.tetbooking.tet_flight_booking.modules.booking.domain.repository;

import com.tetbooking.tet_flight_booking.modules.booking.domain.model.aggregate.Booking;

import java.util.Optional;

public interface BookingRepository {
  Booking save(Booking booking);
  Optional<Booking> findById(Long id);
}
