✈️ Hệ Thống Đặt Vé Máy Bay Trực Tuyến - TetBooking

📝 Giới thiệu Dự án
TetBooking là hệ thống quản lý và đặt vé máy bay tập trung vào giải quyết bài toán đặt vé trong các giai đoạn cao điểm (Lễ, Tết). Hệ thống cho phép người dùng tìm kiếm chuyến bay, giữ chỗ trực tuyến và thanh toán linh hoạt với cơ chế tính giá động theo thời điểm.

Đối tượng sử dụng: Khách hàng cá nhân và Quản trị viên hệ thống.

Tính năng cốt lõi: Quản lý lịch trình, Đặt chỗ (Booking), Thanh toán (Payment), và Thông báo tự động.

Thách thức kỹ thuật: Xử lý lượng truy cập lớn, đảm bảo tính nhất quán dữ liệu khi đặt chỗ đồng thời, và quản lý logic nghiệp vụ phức tạp về giá vé.

🏗️ Kiến trúc Hệ thống
Dự án áp dụng mô hình Microservices kết hợp với Clean Architecture và Domain-Driven Design (DDD) nhằm đảm bảo khả năng mở rộng, dễ bảo trì và tách biệt hoàn toàn logic nghiệp vụ khỏi các chi tiết kỹ thuật.


booking/
├── api/                                # Tầng Giao diện (Presentation Layer)
│   ├── controller/
│   │   └── BookingController.java      # Tiếp nhận REST request, điều phối dữ liệu
│   ├── request/
│   │   └── CreateBookingRequest.java   # DTO thô từ Client (có Bean Validation)
│   ├── response/
│   │   └── BookingResponse.java        # DTO trả về cho Frontend (đã format đẹp)
│   ├── mapper/
│   │   └── BookingApiMapper.java       # MapStruct: Request -> Command | Domain -> Response
│   └── exception/
│       └── GlobalExceptionHandler.java  # Bắt lỗi Domain/Application để trả về mã HTTP (400, 404, 500)
│
├── application/                         # Tầng Ứng dụng (Orchestration Layer)
│   ├── dto/
│   │   ├── request/
│   │   │   └── BookingCommand.java     # Dữ liệu "sạch" mang tính thực thi (Immutable)
│   │   └── response/
│   │       └── BookingResult.java      # DTO trung gian trả ngược về API
│   ├── port/                           # Các "Cổng" giao tiếp (Interface)
│   │   ├── in/                         # Cổng VÀO (Inbound Ports)
│   │   │   └── CreateBookingUseCase.java # Định nghĩa chức năng nghiệp vụ (thay thế folder usecase cũ)
│   │   └── out/                        # Cổng RA (Outbound Ports)
│   │       ├── FlightPort.java         # Interface gọi sang module Flight để check chỗ
│   │       ├── BookingRepository.java  # Interface định nghĩa lưu trữ
│   │       └── NotificationPort.java   # Interface gửi thông báo (Mail, Kafka)
│   ├── service/                        # Triển khai UseCase (Application Services)
│   │   └── CreateBookingService.java   # Điều phối: Check Port -> Gọi Domain -> Lưu Infra
│   └── mapper/
│       └── BookingDtoMapper.java       # Chuyển đổi DTO nội bộ tầng Application
│
├── domain/                              # Tầng Lõi Nghiệp vụ (Business Core) - Pure Java
│   ├── model/
│   │   ├── aggregate/
│   │   │   └── Booking.java            # Aggregate Root: Chứa logic tính giá vé Tết, thay đổi trạng thái
│   │   ├── entity/
│   │   │   ├── Passenger.java          # Thông tin hành khách (Entity)
│   │   │   └── Ticket.java             # Chi tiết vé (Entity)
│   │   ├── valueobject/
│   │   │   ├── BookingId.java          # Strongly Typed ID (UUID)
│   │   │   ├── BookingStatus.java      # Enum: PENDING, CONFIRMED, CANCELLED
│   │   │   └── Price.java              # Value Object: Logic tiền tệ & phụ thu cao điểm Tết
│   │   └── exception/
│   │       └── FlightFullException.java # Lỗi vi phạm quy tắc nghiệp vụ (Domain Exception)
│   ├── repository/
│   │   └── BookingRepository.java      # Interface lưu trữ (Định nghĩa hợp đồng cho Persistence)
│   └── service/
│       └── PricingDomainService.java   # Domain Service: Khi logic giá vé vượt quá phạm vi 1 Entity
│
└── infrastructure/                      # Tầng Hạ tầng (Technical Details)
├── persistence/                    # Nhóm xử lý Database (JPA/Hibernate)
│   ├── entity/                
│   │   └── BookingJpaEntity.java   # Mapping trực tiếp với Database (UUID Primary Key)
│   ├── repository/            
│   │   └── SpringDataBookingRepo.java # Interface extends JpaRepository
│   ├── mapper/                
│   │   └── BookingPersistenceMapper.java # MapStruct: Domain Entity <-> JPA Entity
│   └── adapter/              
│       └── BookingRepositoryImpl.java # Triển khai thực tế interface BookingRepository
├── messaging/                      # Nhóm xử lý Message Broker (Kafka)
│   ├── publisher/             
│   │   └── KafkaNotificationAdapter.java # Triển khai NotificationPort gửi sự kiện đặt vé
│   └── consumer/              
│       └── PaymentResultConsumer.java # Lắng nghe kết quả thanh toán
└── client/                         # Nhóm gọi module nội bộ hoặc bên thứ 3
└── FlightServiceAdapter.java   # Triển khai FlightPort (Gọi sang module Flight qua FeignClient)
