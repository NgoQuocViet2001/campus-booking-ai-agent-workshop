# Project rules

Các quy ước này áp dụng cho mọi thay đổi trong repo UniBooking.

## Trước khi sửa code

1. Xác định rõ phạm vi, acceptance criteria và nguồn yêu cầu có thẩm quyền.
2. Đọc code, test, migration và tài liệu liên quan trước khi đề xuất thay đổi.
3. Dùng Skill `.agents/skills/campus-booking-requirement-to-code/SKILL.md` khi yêu cầu cần chuyển thành test và code.
4. Ghi rõ điểm chưa đủ thông tin hoặc mâu thuẫn giữa các nguồn; không tự chọn một cách hiểu nếu hành vi sản phẩm bị ảnh hưởng.
5. Chỉ truy cập tài liệu, hệ thống và công cụ đã được phê duyệt cho công việc hiện tại.

## Kiến trúc và dữ liệu

- Controller nhận request và trả response; business rule nằm trong service.
- Repository chỉ xử lý truy cập dữ liệu; request/response đi qua DTO.
- JSON dùng `camelCase`; database dùng `snake_case`; nội dung UI dùng tiếng Việt có dấu.
- Backend là nơi kiểm tra quyền và business rule; frontend chỉ hỗ trợ phản hồi sớm.
- Không sửa migration đã được chia sẻ. Thay đổi schema hoặc dữ liệu tham chiếu cần migration mới.
- Không hardcode host, dữ liệu nghiệp vụ, token, password thật hoặc secret.
- Access token không lưu trong `localStorage` hoặc `sessionStorage`; refresh token chỉ ở HttpOnly cookie.

## Công cụ và quyền truy cập

- Kết nối MCP hoặc connector phải nằm trong phạm vi được cấp quyền.
- Mặc định dùng quyền chỉ đọc; chỉ ghi, push, mở PR hoặc thay đổi hệ thống ngoài khi có yêu cầu rõ ràng.
- Không chuyển source code, log, schema, dữ liệu hoặc secret sang dịch vụ ngoài phạm vi được phép.
- Nếu dự án không cho phép dùng AI Agent hoặc không cho phép truy cập một nguồn dữ liệu, giới hạn đó được áp dụng tuyệt đối.

## Cách làm việc

- Tạo branch riêng cho thay đổi; không code trực tiếp trên `main`.
- Không tự bổ sung chức năng ngoài acceptance criteria đã xác nhận.
- Giữ diff nhỏ, có thể review và phù hợp với cấu trúc hiện có.
- Không tự commit, push, mở PR, merge hoặc deploy nếu chưa có yêu cầu tương ứng.

## Kiểm tra trước khi kết thúc

- Viết hoặc cập nhật test cho hành vi thay đổi.
- Chạy backend test; khi sửa frontend, chạy cả lint và build.
- Kiểm tra `git diff` và báo rõ file thay đổi, lệnh kiểm tra, kết quả và phần chưa kiểm chứng.
