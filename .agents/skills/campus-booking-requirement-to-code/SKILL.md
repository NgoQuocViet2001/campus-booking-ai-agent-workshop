---
name: campus-booking-requirement-to-code
description: Phân tích yêu cầu nghiệp vụ UniBooking từ các nguồn đã được phê duyệt, làm rõ mâu thuẫn, chuyển thành acceptance criteria, test và thay đổi code có thể kiểm chứng.
---

# Campus Booking: requirement to code

Skill này mô tả quy trình tái sử dụng cho thay đổi nghiệp vụ. Rule trong `AGENTS.md` luôn được áp dụng trước Skill.

## Khi nào dùng

Dùng khi một yêu cầu cần một hoặc nhiều bước sau:

- tổng hợp thông tin từ issue, tài liệu nghiệp vụ, bảng test, thiết kế hoặc trao đổi đã được phê duyệt;
- xác định câu hỏi cần làm rõ;
- tìm vùng code bị ảnh hưởng;
- viết test thể hiện hành vi mong muốn;
- sửa backend hoặc frontend;
- chuẩn bị diff để review.

## Quy trình

### 1. Kiểm tra phạm vi và quyền

Đọc `AGENTS.md` và Rule theo thư mục. Xác nhận nguồn nào được phép đọc, hệ thống nào được phép kết nối và hành động ngoài repo nào được phép thực hiện.

Mặc định:

- chỉ đọc nguồn cần thiết cho yêu cầu;
- không truy cập dữ liệu production;
- không ghi ra hệ thống ngoài, commit, push hoặc mở PR khi chưa có yêu cầu rõ ràng;
- không dùng một connector khác để vượt qua giới hạn đã được đặt ra.

### 2. Đánh giá nguồn yêu cầu

Dùng `references/source-evaluation.md` để phân loại từng nguồn. Với mỗi yêu cầu, ghi lại:

- nội dung có thể kiểm chứng;
- nguồn và phiên bản;
- phạm vi áp dụng;
- điểm chưa rõ hoặc xung đột;
- câu hỏi cần xác nhận.

Dùng `templates/requirement-review.md` để chuẩn hóa kết quả phân tích.

### 3. Chốt hành vi trước khi code

Không tự suy đoán khi các nguồn khác nhau về trạng thái booking, thời gian, mã lỗi, quyền truy cập hoặc phạm vi dữ liệu. Chuyển phần đã xác nhận thành acceptance criteria theo dạng Given / When / Then.

### 4. Tìm vùng code bị ảnh hưởng

Với thay đổi booking, kiểm tra tối thiểu:

- DTO nhận request;
- service chứa business rule;
- repository hoặc query liên quan;
- exception handler và API error contract;
- form frontend hiển thị lỗi;
- migration hoặc dữ liệu local nếu có;
- test hiện có.

Chỉ sửa vùng cần thiết để đáp ứng acceptance criteria.

### 5. Viết test trước phần sửa

Ưu tiên các trường hợp:

- happy path;
- giá trị ngay tại biên và ngay ngoài biên;
- từng trạng thái domain có ảnh hưởng;
- dữ liệu khác scope, chẳng hạn phòng khác hoặc người dùng khác;
- quyền truy cập;
- concurrent request nếu rule phụ thuộc dữ liệu đang thay đổi.

Chạy test trước khi sửa để xác nhận test có thể tái hiện hành vi hiện tại.

### 6. Implement thay đổi nhỏ nhất

- Đặt business rule ở một nơi có tên rõ nghĩa.
- Giữ controller mỏng và API error contract ổn định.
- Query chỉ lấy dữ liệu cần cho rule.
- Không đổi schema nếu yêu cầu không cần.
- Không sửa UI nếu frontend đã hiển thị đúng lỗi an toàn từ API.

### 7. Kiểm tra và báo cáo

Backend:

```powershell
cd backend
.\mvnw.cmd test
```

Frontend khi có thay đổi:

```bash
cd frontend
npm run lint
npm run build
```

Kết quả cuối cùng phải nêu:

- yêu cầu và acceptance criteria đã chốt;
- file đã thay đổi;
- test đã chạy cùng kết quả;
- giả định còn lại;
- rủi ro hoặc phần chưa kiểm chứng.
