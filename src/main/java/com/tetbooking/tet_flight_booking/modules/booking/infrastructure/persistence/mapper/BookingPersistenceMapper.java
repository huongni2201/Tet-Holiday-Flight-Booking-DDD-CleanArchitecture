package com.tetbooking.tet_flight_booking.modules.booking.infrastructure.persistence.mapper;

import com.tetbooking.tet_flight_booking.modules.booking.domain.model.aggregate.Booking;
import com.tetbooking.tet_flight_booking.modules.booking.infrastructure.persistence.entity.BookingJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookingPersistenceMapper {

  // Chuyển từ Domain sang JPA để chuẩn bị INSERT/UPDATE vào DB
  // Nếu các field name khớp nhau hoàn toàn, MapStruct sẽ tự xử lý.
  @Mapping(source = "id.value", target = "id")
  BookingJpaEntity toJpaEntity(Booking domain);

  // Chuyển từ JPA (dữ liệu lấy từ DB lên) sang Domain để thực hiện nghiệp vụ
  @Mapping(source = "id", target = "id.value")
  Booking toDomain(BookingJpaEntity jpaEntity);
}
