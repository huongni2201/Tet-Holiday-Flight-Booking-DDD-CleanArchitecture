package com.tetbooking.tet_flight_booking.modules.booking.api.response;

import lombok.Data;

@Data
public class BookingResponse {
  private Long bookingId;
  private String passengerName;
  private String flightInfo; // Ví dụ: "VN123 - Ha Noi to HCM"
  private String formattedTotalPrice; // Ví dụ: "2,500,000 VNĐ"
  private String status;
  private String note; // Ví dụ: "Vui lòng thanh toán trong 15 phút"
}
