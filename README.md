# UniBooking — Campus Booking System

UniBooking là hệ thống quản lý đặt phòng học và phòng họp trong khuôn viên trường. Ứng dụng gồm React/Vite, Spring Boot và PostgreSQL, được đóng gói để chạy toàn bộ môi trường local bằng Docker Compose.

## Chức năng chính

- Đăng ký, đăng nhập và duy trì phiên bằng access token cùng HttpOnly refresh cookie.
- Tìm phòng, xem lịch phòng và tạo yêu cầu đặt phòng.
- Theo dõi, hủy và xem lịch sử yêu cầu.
- Duyệt hoặc từ chối yêu cầu; quản lý phòng, lịch và người dùng.
- Gửi thông báo theo thay đổi trạng thái booking.

## Kiến trúc

```text
Browser
  │
  ▼
React/Vite ── /api ──► Spring Boot ──► PostgreSQL
                           │
                           └── Flyway migrations
```

| Thành phần | Công nghệ | Cổng local mặc định |
| --- | --- | ---: |
| Frontend | React 19, Vite, Nginx | `13000` |
| Backend | Java 21, Spring Boot | `18080` |
| Database | PostgreSQL 16 | `15432` |

## Khởi động nhanh

Yêu cầu: Docker Desktop hoặc Docker Engine có Docker Compose.

```bash
docker compose up -d --build
```

Sau khi các container sẵn sàng:

- Ứng dụng: http://localhost:13000
- Backend API: http://localhost:18080/api
- Health check: http://localhost:18080/api/health

Docker Compose dùng cấu hình local mặc định. Có thể sao chép `.env.example` thành `.env` để đổi cổng hoặc thông tin kết nối.

## Dữ liệu phát triển local

Môi trường local có một bộ dữ liệu tối thiểu để kiểm tra các luồng chính. Các tài khoản dưới đây chỉ dành cho máy phát triển:

| Vai trò | Email | Mật khẩu |
| --- | --- | --- |
| Sinh viên | `student@local.test` | `localdev123` |
| Quản trị viên | `admin@local.test` | `localdev123` |

Không sử dụng tài khoản, mật khẩu hoặc JWT secret mặc định trong môi trường dùng chung hay production.

## Phát triển không dùng toàn bộ Docker stack

Khởi động database:

```bash
docker compose up -d db
```

Backend trên PowerShell:

```powershell
cd backend
Copy-Item .env.example .env
.\mvnw.cmd spring-boot:run
```

Frontend:

```bash
cd frontend
cp .env.example .env
npm ci
npm run dev
```

## Kiểm tra

Backend:

```powershell
cd backend
.\mvnw.cmd test
```

Frontend:

```bash
cd frontend
npm ci
npm run lint
npm run build
```

## Làm sạch môi trường local

```bash
docker compose down
```

Xóa cả volume PostgreSQL và tạo lại dữ liệu local từ đầu:

```bash
docker compose down -v
docker compose up -d --build
```

Lệnh `down -v` xóa dữ liệu trong volume của project Compose hiện tại.

## Quy ước phát triển

- Rule chung: `AGENTS.md`.
- Rule theo phạm vi: `backend/AGENTS.md` và `frontend/AGENTS.md`.
- Quy trình phân tích yêu cầu: `.agents/skills/campus-booking-requirement-to-code/SKILL.md`.
- Backend: `backend/README.md`.
- Frontend: `frontend/README.md`.
- Database: `database/README.md`.

Không commit `.env`, secret, token, dữ liệu production hoặc file build phát sinh.
