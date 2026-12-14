# LAB 03: SQLITE

![Android](https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=white) ![Java](https://img.shields.io/badge/Java-ED8B00) ![SQLite](https://img.shields.io/badge/SQLite-003B57?logo=sqlite&logoColor=white)

## Thông tin sinh viên

- **Họ và tên:** Trần Thị Phương Linh
- **MSSV:** 24520971
- **Môn học:** NT118.R12 – Phát triển ứng dụng trên thiết bị di động
- **GVHD:** TS. Phan Xuân Thiện

## Yêu cầu thực hành

### Bài 1: Quản lý Contact với ListView và SQLite

- Tạo cơ sở dữ liệu `contactsManager` với bảng `contacts` gồm `id`, `name`, `phone_number`.
- Xây dựng lớp `Contact` và lớp `DatabaseHandler` kế thừa `SQLiteOpenHelper`.
- Thực hiện các thao tác thêm, đọc, cập nhật và xóa Contact (CRUD).
- Hiển thị danh sách Contact bằng ListView.
- Xóa Contact khỏi cơ sở dữ liệu khi nhấn giữ (Long Click) và xác nhận xóa.

### Bài 2: Quản lý sinh viên với RecyclerView và SQLite

- Tạo cơ sở dữ liệu `StudentManager.db` với bảng `students` gồm ID, MSSV, họ tên, email và số điện thoại.
- Hiển thị danh sách sinh viên bằng RecyclerView kết hợp CardView.
- Thêm sinh viên mới thông qua FloatingActionButton.
- Chuyển sang màn hình chi tiết khi chọn một sinh viên.
- Thực hiện chức năng xem, cập nhật và xóa sinh viên.
- Lưu trữ dữ liệu bằng SQLite và cập nhật danh sách sau khi thay đổi.
