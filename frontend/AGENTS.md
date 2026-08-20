# Frontend rules

Quy ước này áp dụng trong `frontend/` và bổ sung cho `../AGENTS.md`.

## Trước khi sửa

1. Đọc `../AGENTS.md`, API contract và thiết kế đã được phê duyệt.
2. Xác định route, API module, page, component và style liên quan.
3. Dùng Skill `../.agents/skills/campus-booking-requirement-to-code/SKILL.md` cho thay đổi nghiệp vụ.
4. Thiết kế quyết định cách hiển thị; backend contract quyết định business rule.

## Cấu trúc và UI

- Không dồn logic vào `App.jsx`.
- API theo domain đặt trong `src/api`; không rải `fetch` trực tiếp ở nhiều page.
- Mỗi route có page component riêng trong `pages/student` hoặc `pages/admin`.
- Giữ design token và component hiện có; không tạo màn hình hoặc modal ngoài phạm vi.
- Nội dung UI dùng tiếng Việt có dấu.
- Khi API trả lỗi an toàn để hiển thị, giữ dữ liệu form và đưa lỗi tới đúng vùng liên quan.

## Auth và session

- Access token chỉ nằm trong auth state.
- Refresh token chỉ nằm trong HttpOnly cookie.
- Không lưu token trong `localStorage` hoặc `sessionStorage`.
- Backend mới là nơi kiểm tra quyền thật.

## Kiểm tra

```bash
npm run lint
npm run build
```

Thay đổi form cần smoke test validation local, lỗi API và trường hợp gửi thành công. Thay đổi auth hoặc route cần kiểm tra refresh, redirect theo role và logout.
