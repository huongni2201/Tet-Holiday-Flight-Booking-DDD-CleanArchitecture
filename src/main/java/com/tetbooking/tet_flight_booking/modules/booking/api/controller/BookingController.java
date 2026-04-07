package com.tetbooking.tet_flight_booking.modules.booking.api.controller;

import com.tetbooking.tet_flight_booking.modules.booking.api.mapper.BookingApiMapper;
import com.tetbooking.tet_flight_booking.modules.booking.api.request.CreateBookingRequest;
import com.tetbooking.tet_flight_booking.modules.booking.api.response.BookingResponse;
import com.tetbooking.tet_flight_booking.modules.booking.application.dto.request.BookingCommand;
import com.tetbooking.tet_flight_booking.modules.booking.application.usecase.CreateBookingUseCase;
import com.tetbooking.tet_flight_booking.modules.booking.domain.model.aggregate.Booking;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {
  private final CreateBookingUseCase createBookingUseCase;
  private final BookingApiMapper mapper;

  @PostMapping
  public ResponseEntity<BookingResponse> createBooking(@RequestBody @Valid CreateBookingRequest request) {
    // 1. Map từ JSON Request sang Command (DTO tầng Application)
    BookingCommand command = mapper.toCommand(request);

    // 2. Gọi Use Case xử lý
    Booking result = createBookingUseCase.execute(command);

    // 3. Trả về kết quả đã được format
    return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(result));
  }
}
