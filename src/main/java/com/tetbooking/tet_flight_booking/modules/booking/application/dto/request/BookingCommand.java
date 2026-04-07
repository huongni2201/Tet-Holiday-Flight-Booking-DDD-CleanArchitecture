package com.tetbooking.tet_flight_booking.modules.booking.application.dto.request;

import lombok.Builder;

@Builder
public record BookingCommand(
    Long flightId,
    String passengerName,
    double basePrice,
    boolean tetSeason,

    // ĐÂY LÀ ĐIỂM KHÁC BIỆT:
    // UserID được lấy từ Token/SecurityContext ở Controller,
    // chứ khách hàng không gửi field này lên.
    Long createdByUserId,

    // Có thể thêm các thông tin hệ thống tự áp dụng
    String deviceType, // Ví dụ: "Web" hoặc "Mobile"
    String clientIp
) {}
