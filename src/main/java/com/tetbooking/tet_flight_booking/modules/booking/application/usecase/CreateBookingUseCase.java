package com.tetbooking.tet_flight_booking.modules.booking.application.usecase;

import com.tetbooking.tet_flight_booking.modules.booking.application.dto.request.BookingCommand;
import com.tetbooking.tet_flight_booking.modules.booking.domain.model.aggregate.Booking;

/**
 * Interface đại diện cho một nghiệp vụ (Use Case) cụ thể của hệ thống.
 * Tầng API sẽ gọi qua interface này thay vì gọi trực tiếp vào class Service.
 */
public interface CreateBookingUseCase {

  /**
   * Thực hiện quy trình đặt vé máy bay.
   * * @param command Chứa toàn bộ dữ liệu cần thiết đã được chuẩn hóa.
   * @return Domain Entity 'Booking' chứa thông tin kết quả sau khi xử lý.
   */
  Booking execute(BookingCommand command);
}