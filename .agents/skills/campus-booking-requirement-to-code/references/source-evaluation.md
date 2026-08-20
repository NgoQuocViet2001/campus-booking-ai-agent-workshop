# Đánh giá nguồn yêu cầu

| Loại nguồn | Giá trị chính | Điểm cần kiểm tra |
| --- | --- | --- |
| Issue hoặc ticket | Phạm vi công việc và acceptance criteria | Trạng thái, phiên bản, người có quyền chốt |
| Tài liệu nghiệp vụ | Rule, thuật ngữ và luồng chính | Ngày cập nhật, phạm vi, điểm đang để ngỏ |
| Trao đổi công việc | Bối cảnh phát sinh và ngôn ngữ vận hành | Có thể thiếu chi tiết hoặc chưa phải quyết định cuối |
| Bảng test | Ví dụ cụ thể và các giá trị biên | Không thay thế cho business rule gốc |
| Thiết kế | Vị trí, trạng thái và cách hiển thị | Không tự quyết định rule backend |
| API contract | Request, response và error contract | Cần thống nhất với hành vi nghiệp vụ |
| Code và test hiện tại | Hành vi đang được triển khai | Không tự động đồng nghĩa với hành vi đúng |

## Nguyên tắc xử lý xung đột

1. Không mặc định nguồn có hình thức trang trọng hơn luôn đúng hơn.
2. Xác định nguồn có thẩm quyền cho đúng loại quyết định.
3. Ghi rõ điểm xung đột bằng câu có thể trả lời dứt khoát.
4. Chỉ chuyển sang implement sau khi phần ảnh hưởng hành vi đã được xác nhận.
5. Lưu quyết định cuối cùng vào issue, tài liệu hoặc nguồn chính thức của dự án.
