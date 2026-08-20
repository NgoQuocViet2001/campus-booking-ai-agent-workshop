# Pull Request

## Mục tiêu

Mô tả vấn đề và kết quả cần đạt.

## Phạm vi thay đổi

- ...

## Acceptance criteria

- [ ] ...

## Kiểm tra

- [ ] Backend test đã chạy hoặc không bị ảnh hưởng
- [ ] Frontend lint/build đã chạy hoặc không bị ảnh hưởng
- [ ] Smoke test luồng thành công và lỗi liên quan đã chạy
- [ ] Phân quyền đã được kiểm tra nếu có thay đổi auth/API
- [ ] Concurrent request đã được xem xét nếu thay đổi rule phụ thuộc dữ liệu

Lệnh và kết quả:

```text

```

## Database

- [ ] Không ảnh hưởng database
- [ ] Có migration mới và không sửa migration đã chia sẻ
- [ ] Entity/schema đã được kiểm tra bằng Hibernate validation

## API và UI

- API contract thay đổi:
- UI thay đổi:
- Ảnh hoặc video kiểm chứng nếu có:

## Security và dữ liệu

- [ ] Không commit `.env`, secret, token hoặc dữ liệu production
- [ ] Không trả field nhạy cảm qua API
- [ ] Quyền truy cập và phạm vi công cụ đã được tuân thủ

## Ghi chú review

- Rủi ro còn lại:
- Phần chưa kiểm chứng:
