package com.tetbooking.tet_flight_booking.modules.booking.domain.model.aggregate;

import com.tetbooking.tet_flight_booking.modules.booking.domain.model.valueobject.BookingId;
import lombok.Getter;

@Getter
public class Booking {
  private BookingId id;
  private String passengerName;
  private double totalPrice;
  private String status;

  // Logic nghiệp vụ: Tính phụ thu vé Tết
  public static Booking createNewBooking(String name, double basePrice, boolean isTet) {
    Booking booking = new Booking();
    booking.id = BookingId.generate();
    booking.passengerName = name;
    booking.status = "PENDING";

    // Logic nghiệp vụ "giàu có" (Rich Domain Model)
    double surcharge = isTet ? basePrice * 0.2 : 0; // Phụ thu 20% ngày Tết
    booking.totalPrice = basePrice + surcharge;

    return booking;
  }

  public void confirmPayment() {
    this.status = "CONFIRMED";
  }
}
