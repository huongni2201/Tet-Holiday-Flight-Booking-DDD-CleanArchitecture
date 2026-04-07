package com.tetbooking.tet_flight_booking.modules.booking.api.mapper;

import com.tetbooking.tet_flight_booking.modules.booking.api.request.CreateBookingRequest;
import com.tetbooking.tet_flight_booking.modules.booking.api.response.BookingResponse;
import com.tetbooking.tet_flight_booking.modules.booking.application.dto.request.BookingCommand;
import com.tetbooking.tet_flight_booking.modules.booking.domain.model.aggregate.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookingApiMapper {

  // 1. Map từ Request (API) sang Command (Application)
  BookingCommand toCommand(CreateBookingRequest request);

  // 2. Map từ Domain Entity (Kết quả xử lý) sang Response (JSON trả về)
  @Mapping(source = "id", target = "bookingId")
  @Mapping(target = "formattedTotalPrice", expression = "java(String.format(\"%,.0f VNĐ\", booking.getTotalPrice()))")
  @Mapping(target = "note", constant = "Vui lòng thanh toán trước khi hết hạn giữ chỗ (15p).")
  BookingResponse toResponse(Booking booking);
}
