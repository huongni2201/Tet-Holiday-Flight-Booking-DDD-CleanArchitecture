package com.tetbooking.tet_flight_booking.modules.booking.domain.model.valueobject;


import lombok.Value;

import java.io.Serializable;
import java.util.UUID;

@Value // Annotation của Lombok giúp class thành Immutable
public class BookingId implements Serializable {
  UUID value;

  public static BookingId generate() {
    return new BookingId(UUID.randomUUID());
  }

  public static BookingId of(String uuidString) {
    return new BookingId(UUID.fromString(uuidString));
  }

  public static BookingId of(UUID value) {
    return new BookingId(value);
  }
}
