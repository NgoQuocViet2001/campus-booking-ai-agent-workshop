# Backend rules

Quy ước này áp dụng trong `backend/` và bổ sung cho `../AGENTS.md`.

## Trước khi sửa

1. Đọc `../AGENTS.md` và yêu cầu đã được phê duyệt.
2. Kiểm tra DTO, service, repository, migration và test liên quan.
3. Dùng Skill `../.agents/skills/campus-booking-requirement-to-code/SKILL.md` cho thay đổi nghiệp vụ.
4. Không implement theo phỏng đoán khi business rule chưa rõ.

## Cấu trúc

- Controller mỏng, không chứa business rule.
- Service xử lý nghiệp vụ và transaction.
- Repository chỉ truy cập dữ liệu.
- DTO kiểm soát request/response; không trả entity nếu có field cần ẩn.
- Lỗi API giữ format `{ "error": { "code", "message", "field" } }`.

## Database và bảo mật

- Không sửa migration cũ; tạo migration mới khi cần đổi schema hoặc dữ liệu tham chiếu.
- Không hardcode dữ liệu nghiệp vụ trong service hoặc controller.
- Không log token, password hoặc dữ liệu nhạy cảm.
- Endpoint cần quyền phải được bảo vệ ở backend.
- Thay đổi kiểm tra xung đột lịch phải xem xét transaction và concurrent request.

## Kiểm tra

```powershell
.\mvnw.cmd test
```

Thay đổi API cần smoke test cả trường hợp thành công, validation, lỗi nghiệp vụ và phân quyền liên quan.
