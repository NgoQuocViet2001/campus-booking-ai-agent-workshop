# Database

UniBooking dùng PostgreSQL; schema và dữ liệu tham chiếu được quản lý bằng Flyway.

## Migration

Migration nằm tại:

```text
backend/src/main/resources/db/migration
```

Khi backend khởi động, Flyway tự áp dụng migration chưa chạy. Các nhóm migration hiện có:

- tạo schema phòng, người dùng, booking, lịch sử trạng thái và thông báo;
- bổ sung dữ liệu tham chiếu bắt buộc như role và loại phòng;
- tạo dữ liệu tối thiểu cho môi trường phát triển local.

Migration đã được chia sẻ không được chỉnh sửa. Thay đổi schema, dữ liệu tham chiếu hoặc seed cần một migration mới có version lớn hơn.

## Cấu hình local

| Thông tin | Nguồn cấu hình | Mặc định Docker Compose |
| --- | --- | --- |
| Host | môi trường chạy | `localhost` |
| Port | `DB_PORT` | `15432` |
| Database | `POSTGRES_DB` | `campus_booking_db` |
| User | `POSTGRES_USER` | `postgres` |
| Password | `POSTGRES_PASSWORD` | `postgres` |

Giá trị mặc định chỉ dành cho máy phát triển. Môi trường dùng chung hoặc production phải cung cấp thông tin xác thực riêng.

## Nguyên tắc

- Schema được thay đổi bằng migration, không sửa thủ công trên từng máy.
- Hibernate dùng `ddl-auto=validate`; khác biệt giữa entity và schema làm backend dừng khi khởi động.
- Dữ liệu production, database backup và thông tin đăng nhập thật không nằm trong repo.
- Seed local không được dùng làm nguồn dữ liệu cho môi trường production.
