insert into rooms (
    room_type_id,
    code,
    name,
    location,
    building,
    floor,
    capacity,
    area_square_meters,
    equipment,
    status,
    description
)
select
    rt.id,
    seed.code,
    seed.name,
    seed.location,
    seed.building,
    seed.floor,
    seed.capacity,
    seed.area_square_meters,
    seed.equipment,
    seed.status,
    seed.description
from room_types rt
join (
    values
        ('CLASSROOM', 'A1-401', 'Phòng học A1-401', 'Khu học tập A', 'A1', '4', 40, 72, 'Máy chiếu, micro, bảng', 'AVAILABLE', 'Dữ liệu phát triển local'),
        ('CLASSROOM', 'A1-402', 'Phòng học A1-402', 'Khu học tập A', 'A1', '4', 35, 65, 'Máy chiếu, bảng', 'AVAILABLE', 'Dữ liệu phát triển local'),
        ('LAB_ROOM', 'LAB-501', 'Phòng máy LAB-501', 'Khu học tập A', 'A1', '5', 30, 80, '30 máy tính, máy chiếu', 'MAINTENANCE', 'Dữ liệu phát triển local cho trạng thái bảo trì')
) as seed(room_type_code, code, name, location, building, floor, capacity, area_square_meters, equipment, status, description)
    on seed.room_type_code = rt.code
on conflict (code) do update
set name = excluded.name,
    location = excluded.location,
    building = excluded.building,
    floor = excluded.floor,
    capacity = excluded.capacity,
    area_square_meters = excluded.area_square_meters,
    equipment = excluded.equipment,
    status = excluded.status,
    description = excluded.description,
    updated_at = now();

insert into users (role_id, student_code, class_name, full_name, email, password_hash, phone, active)
select
    r.id,
    seed.student_code,
    seed.class_name,
    seed.full_name,
    seed.email,
    'sha256$a834328f72b22af59d80683b1f8ca24ab9b39e5848624e1689511b1866c2ebd4',
    seed.phone,
    true
from roles r
join (
    values
        ('STUDENT', 'LOCAL-001', 'Local Development', 'Sinh viên mẫu', 'student@local.test', '0900000001'),
        ('STUDENT', 'LOCAL-002', 'Local Development', 'Nhóm học tập mẫu', 'student2@local.test', '0900000002'),
        ('ADMIN', null, null, 'Quản trị hệ thống', 'admin@local.test', '0900000099')
) as seed(role_code, student_code, class_name, full_name, email, phone)
    on seed.role_code = r.code
on conflict (email) do update
set role_id = excluded.role_id,
    student_code = excluded.student_code,
    class_name = excluded.class_name,
    full_name = excluded.full_name,
    password_hash = excluded.password_hash,
    phone = excluded.phone,
    active = true,
    updated_at = now();

insert into bookings (
    booking_code,
    requester_id,
    room_id,
    booking_for,
    group_name,
    attendee_count,
    title,
    purpose,
    start_time,
    end_time,
    status,
    decided_by,
    decided_at
)
select
    'BK-LOCAL-APPROVED',
    student.id,
    room.id,
    'STUDY_GROUP',
    'Nhóm học tập 01',
    12,
    'Họp nhóm chuẩn bị seminar',
    'Booking mẫu kết thúc lúc 11:00 để kiểm tra các rule liên quan đến lịch phòng.',
    ((current_date + 1) + time '10:00') at time zone 'Asia/Ho_Chi_Minh',
    ((current_date + 1) + time '11:00') at time zone 'Asia/Ho_Chi_Minh',
    'APPROVED',
    admin.id,
    now()
from users student
join rooms room on room.code = 'A1-401'
join users admin on admin.email = 'admin@local.test'
where student.email = 'student2@local.test'
on conflict (booking_code) do nothing;

insert into booking_status_history (booking_id, from_status, to_status, changed_by, reason)
select booking.id, null, 'PENDING', student.id, 'Tạo dữ liệu phát triển local'
from bookings booking
join users student on student.email = 'student2@local.test'
where booking.booking_code = 'BK-LOCAL-APPROVED';

insert into booking_status_history (booking_id, from_status, to_status, changed_by, reason)
select booking.id, 'PENDING', 'APPROVED', admin.id, 'Dữ liệu phát triển đã được duyệt'
from bookings booking
join users admin on admin.email = 'admin@local.test'
where booking.booking_code = 'BK-LOCAL-APPROVED';
