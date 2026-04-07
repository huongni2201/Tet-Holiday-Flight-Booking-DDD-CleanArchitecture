package com.tetbooking.tet_flight_booking.modules.booking.api.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateBookingRequest {
  @NotBlank(message = "Tên hành khách không được để trống")
  private String passengerName;

  @NotNull(message = "Mã chuyến bay là bắt buộc")
  private Long flightId;

  @Min(value = 0, message = "Giá vé không được âm")
  private double basePrice;

  private boolean tetSeason;
}
