# Backend

REST API của UniBooking được xây dựng bằng Java 21, Spring Boot, Spring Security, Spring Data JPA, Flyway và PostgreSQL.

## Cấu trúc

```text
src/main/java/app/
  config/        # Cấu hình dùng chung
  controller/    # REST controller
  dto/           # Request và response contract
  entity/        # JPA entity
  exception/     # API exception và handler
  repository/    # Truy cập dữ liệu
  security/      # Security, JWT và principal
  service/       # Business logic và transaction
src/main/resources/
  application.properties
  db/migration/  # Flyway migrations
```

## Chạy local

Khởi động PostgreSQL từ repo root:

```bash
docker compose up -d db
```

Tạo env và chạy backend trên PowerShell:

```powershell
cd backend
Copy-Item .env.example .env
.\mvnw.cmd spring-boot:run
```

Backend local mặc định chạy tại `http://localhost:8080/api`.

## Cấu hình

| Biến | Ý nghĩa |
| --- | --- |
| `SERVER_PORT` | Cổng backend |
| `SPRING_DATASOURCE_URL` | JDBC URL PostgreSQL |
| `SPRING_DATASOURCE_USERNAME` | Tài khoản database |
| `SPRING_DATASOURCE_PASSWORD` | Mật khẩu database |
| `APP_JWT_SECRET` | Secret ký JWT; phải thay trên môi trường dùng chung |
| `APP_CORS_ALLOWED_ORIGINS` | Danh sách frontend origin, phân tách bằng dấu phẩy |

## API và session

- Endpoint nằm dưới `/api`.
- Access token được gửi bằng `Authorization: Bearer <token>`.
- Refresh token nằm trong HttpOnly cookie `refresh_token`.
- JSON request/response dùng `camelCase`.
- API error dùng format `{ "error": { "code", "message", "field" } }`.
- DTO không trả `passwordHash` hoặc field nhạy cảm.

## Migration

Flyway là nguồn sự thật cho schema và dữ liệu tham chiếu. Hibernate dùng `ddl-auto=validate` để phát hiện khác biệt giữa entity và schema khi khởi động.

Không sửa migration đã được chia sẻ. Thay đổi schema hoặc seed cần migration mới.

Migration `V20260820_001__seed_local_development_data.sql` tạo dữ liệu phục vụ môi trường local. Tài khoản và secret local không được dùng ở production.

## Kiểm tra

```powershell
.\mvnw.cmd test
```

Thay đổi API cần smoke test trường hợp thành công, validation, lỗi nghiệp vụ và phân quyền liên quan.

## Quy ước

- Controller mỏng; business rule nằm trong service.
- Repository chỉ truy cập dữ liệu.
- Thay đổi schema đi qua Flyway migration.
- Không hardcode dữ liệu nghiệp vụ trong service hoặc controller.
- Không log token, password hoặc dữ liệu nhạy cảm.
