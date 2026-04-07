# ✈️ Hệ Thống Đặt Vé Máy Bay Trực Tuyến - TetBooking
### Dự án Đồ án Chuyên ngành - Nhóm 5 Sinh viên Software Engineering

## 📝 Giới thiệu Dự án
**TetBooking** là hệ thống quản lý và đặt vé máy bay tập trung vào giải quyết bài toán đặt vé trong các giai đoạn cao điểm (Lễ, Tết). Hệ thống cho phép người dùng tìm kiếm chuyến bay, giữ chỗ trực tuyến và thanh toán linh hoạt với cơ chế tính giá động theo thời điểm.

* **Đối tượng sử dụng:** Khách hàng cá nhân và Quản trị viên hệ thống.
* **Tính năng cốt lõi:** Quản lý lịch trình, Đặt chỗ (Booking), Thanh toán (Payment), và Thông báo tự động.
* **Thách thức kỹ thuật:** Xử lý lượng truy cập lớn, đảm bảo tính nhất quán dữ liệu khi đặt chỗ đồng thời.

## 🏗️ Kiến trúc Hệ thống
Dự án áp dụng mô hình **Microservices** kết hợp với **Clean Architecture** và **Domain-Driven Design (DDD)**.

---

## 📂 Cấu trúc Module: `booking`

```text
booking/
├── api/                                 # Tầng Giao diện (Presentation Layer)
│   ├── controller/
│   │   └── BookingController.java       # Tiếp nhận REST request
│   ├── request/
│   │   └── CreateBookingRequest.java    # DTO thô & Validation
│   ├── response/
│   │   └── BookingResponse.java         # DTO trả về cho Frontend
│   ├── mapper/
│   │   └── BookingApiMapper.java        # MapStruct: Request -> Command
│   └── exception/
│       └── GlobalExceptionHandler.java   # Xử lý lỗi tập trung
│
├── application/                          # Tầng Ứng dụng (Orchestration Layer)
│   ├── dto/
│   │   ├── request/
│   │   │   └── BookingCommand.java      # Dữ liệu thực thi (Immutable)
│   │   └── response/
│   │       └── BookingResult.java       # DTO nội bộ
│   ├── port/                            # Các "Cổng" giao tiếp (Interface)
│   │   ├── in/                          # Cổng VÀO (Inbound Ports)
│   │   │   └── CreateBookingUseCase.java
│   │   └── out/                         # Cổng RA (Outbound Ports)
│   │       ├── FlightPort.java          # Gọi module Flight
│   │       ├── BookingRepository.java   # Cổng lưu trữ
│   │       └── NotificationPort.java    # Cổng gửi thông báo
│   ├── service/                         # Triển khai UseCase
│   │   └── CreateBookingService.java    # Nhạc trưởng điều phối luồng
│   └── mapper/
│       └── BookingDtoMapper.java        # Mapping tầng Application
│
├── domain/                               # Tầng Lõi Nghiệp vụ (Business Core)
│   ├── model/
│   │   ├── aggregate/
│   │   │   └── Booking.java             # Aggregate Root (Logic chính)
│   │   ├── entity/
│   │   │   ├── Passenger.java           # Thông tin hành khách
│   │   │   └── Ticket.java              # Chi tiết vé
│   │   ├── valueobject/
│   │   │   ├── BookingId.java           # Strongly Typed ID (UUID)
│   │   │   ├── BookingStatus.java       # Enum trạng thái
│   │   │   └── Price.java               # Logic tiền tệ & phí Tết
│   │   └── exception/
│   │       └── FlightFullException.java  # Lỗi nghiệp vụ đặc thù
│   ├── repository/
│   │   └── BookingRepository.java       # Interface Repository
│   └── service/
│       └── PricingDomainService.java    # Logic giá vé phức tạp
│
└── infrastructure/                       # Tầng Hạ tầng (Technical Details)
    ├── persistence/                     # Nhóm xử lý Database
    │   ├── entity/                
    │   │   └── BookingJpaEntity.java    # JPA Entity (Mapping DB)
    │   ├── repository/            
    │   │   └── SpringDataBookingRepo.java
    │   ├── mapper/                
    │   │   └── BookingPersistenceMapper.java
    │   └── adapter/              
    │       └── BookingRepositoryImpl.java # Thực thi Repository Port
    ├── messaging/                       # Nhóm xử lý Message Broker
    │   ├── publisher/             
    │   │   └── KafkaNotificationAdapter.java
    │   └── consumer/              
    │       └── PaymentResultConsumer.java
    └── client/                          # Nhóm gọi API ngoại vi
        └── FlightServiceAdapter.java    # Thực thi FlightPort
