package com.tetbooking.tet_flight_booking.modules.booking.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "bookings")
@Data
public class BookingJpaEntity {
  @Id
  @Column(columnDefinition = "BINARY(16)") // Tối ưu lưu trữ UUID trong MySQL/PostgreSQL
  private UUID id;

  private String passengerName;
  private double totalPrice;
  private String status;
}
