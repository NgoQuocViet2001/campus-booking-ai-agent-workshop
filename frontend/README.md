# Frontend

Giao diện UniBooking được xây dựng bằng React 19, Vite và CSS theo design token của dự án.

## Cấu trúc

```text
src/
  api/          # API client theo domain
  auth/         # Auth context, route guard và route config
  components/   # Component dùng chung
  layouts/      # AppShell, Sidebar, Header và Footer
  pages/        # Page theo vai trò và route
  styles/       # CSS theo khu vực giao diện
  App.jsx
  main.jsx
  index.css
```

## Chạy local

Backend cần chạy trước. Sau đó:

```bash
cd frontend
cp .env.example .env
npm ci
npm run dev
```

Ứng dụng local mặc định chạy tại `http://localhost:5173`; Vite proxy `/api` tới backend.

## Cấu hình

| Biến | Ý nghĩa | Mặc định |
| --- | --- | --- |
| `VITE_PORT` | Cổng Vite dev server | `5173` |
| `VITE_API_HOST` | Backend host cho Vite proxy | `localhost` |
| `VITE_API_PORT` | Backend port cho Vite proxy | `8080` |

## Session và phân quyền

- Access token chỉ nằm trong React auth state.
- Refresh token chỉ nằm trong HttpOnly cookie do backend tạo.
- Không lưu token trong `localStorage` hoặc `sessionStorage`.
- Khi ứng dụng khởi động lại, `POST /api/auth/refresh` được dùng để khôi phục session.
- Backend là nơi kiểm tra quyền; route guard frontend chỉ phục vụ điều hướng và giao diện.

## Quy ước UI

- API call đặt trong `src/api`, không rải `fetch` trực tiếp trong nhiều page.
- Mỗi route có page component riêng.
- AppShell chỉ xử lý layout chung.
- Nội dung UI dùng tiếng Việt có dấu.
- Design token toàn cục nằm trong `src/index.css`; CSS theo feature nằm trong `src/styles`.
- Form giữ lại dữ liệu hợp lệ và hiển thị lỗi API tại vùng liên quan.

## Kiểm tra

```bash
npm run lint
npm run build
```

Thay đổi auth hoặc routing cần smoke test refresh session, redirect theo role và logout. Thay đổi form cần kiểm tra validation local, lỗi API và trường hợp gửi thành công.
