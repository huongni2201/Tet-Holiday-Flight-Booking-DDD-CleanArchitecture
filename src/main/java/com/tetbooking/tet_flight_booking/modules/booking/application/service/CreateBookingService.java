package com.tetbooking.tet_flight_booking.modules.booking.application.service;

import com.tetbooking.tet_flight_booking.modules.booking.application.dto.request.BookingCommand;
import com.tetbooking.tet_flight_booking.modules.booking.application.port.FlightPort;
import com.tetbooking.tet_flight_booking.modules.booking.application.usecase.CreateBookingUseCase;
import com.tetbooking.tet_flight_booking.modules.booking.domain.model.aggregate.Booking;
import com.tetbooking.tet_flight_booking.modules.booking.domain.model.exception.FlightFullException;
import com.tetbooking.tet_flight_booking.modules.booking.domain.repository.BookingRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class CreateBookingService implements CreateBookingUseCase {
  private final BookingRepository bookingRepository; // Interface ở tầng Domain
  private final FlightPort flightPort;              // Interface gọi sang module Flight

  public CreateBookingService(BookingRepository bookingRepository, FlightPort flightPort) {
    this.bookingRepository = bookingRepository;
    this.flightPort = flightPort;
  }

  @Override
  public Booking execute(BookingCommand command) {
    // 1. Kiểm tra chuyến bay (gọi qua Port)
    if (!flightPort.isAvailable(command.flightId())) {
      throw new FlightFullException("Chuyến bay đã hết chỗ!");
    }

    // 2. Khởi tạo Domain Entity (Aggregate Root)
    // Logic tính giá vé Tết sẽ nằm TRONG Entity Booking
    Booking booking = Booking.createNewBooking(
        command.passengerName(),
        command.basePrice(),
        command.tetSeason()
    );

    return bookingRepository.save(booking);
  }
}