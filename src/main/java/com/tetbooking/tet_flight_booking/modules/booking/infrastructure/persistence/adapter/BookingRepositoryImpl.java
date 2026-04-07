package com.tetbooking.tet_flight_booking.modules.booking.infrastructure.persistence.adapter;

import com.tetbooking.tet_flight_booking.modules.booking.domain.model.aggregate.Booking;
import com.tetbooking.tet_flight_booking.modules.booking.domain.repository.BookingRepository;
import com.tetbooking.tet_flight_booking.modules.booking.infrastructure.persistence.mapper.BookingPersistenceMapper;
import com.tetbooking.tet_flight_booking.modules.booking.infrastructure.persistence.repository.SpringDataBookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class BookingRepositoryImpl implements BookingRepository {
  private final SpringDataBookingRepository jpaRepository;
  private final BookingPersistenceMapper mapper;

  @Override
  public Booking save(Booking booking) {
    // 1. Chuyển từ Domain Entity sang JPA Entity (có @Table, @Column)
    var jpaEntity = mapper.toJpaEntity(booking);

    // 2. Lưu xuống DB thật
    var savedEntity = jpaRepository.save(jpaEntity);

    // 3. Chuyển ngược lại Domain để trả về cho tầng Application
    return mapper.toDomain(savedEntity);
  }

  @Override
  public Optional<Booking> findById(Long id) {
    return Optional.empty();
  }
}