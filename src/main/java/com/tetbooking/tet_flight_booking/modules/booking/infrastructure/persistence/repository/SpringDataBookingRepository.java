package com.tetbooking.tet_flight_booking.modules.booking.infrastructure.persistence.repository;

import com.tetbooking.tet_flight_booking.modules.booking.infrastructure.persistence.entity.BookingJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SpringDataBookingRepository extends JpaRepository<BookingJpaEntity, UUID> {
}
