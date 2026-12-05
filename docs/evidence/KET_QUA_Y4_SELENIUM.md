# Kết quả Y4 — Kiểm thử giao diện Selenium

- **Kết quả:** ĐẠT (`BUILD SUCCESS`)
- **Ngày chạy:** 05/12/2026
- **Tổng:** 3 test; 0 lỗi; 0 thất bại; 0 bỏ qua.
- **Test giao diện:** `HospitalUiSmokeTest.registersLogsInAndPerformsUserCrud` — đăng ký bệnh nhân giả lập, đăng nhập/đăng xuất, đăng nhập admin, khóa/mở khóa và xóa bệnh nhân.
- **Test đơn vị trong cùng lần chạy smoke:** 2 test được đánh dấu `smoke`; cả hai đạt.
- **Môi trường kiểm thử:** Java 25.0.1, Chrome 158.0.8127.38, ChromeDriver 158.0.8127.88, cơ sở dữ liệu H2 riêng.
- **Dữ liệu:** email ngẫu nhiên ở miền `example.test`; không sử dụng dữ liệu bệnh nhân thật.

## Cách xem báo cáo sau khi chạy

- Surefire: `target/surefire-reports/com.hospital.HospitalUiSmokeTest.txt` và XML cùng tên.
- Extent: `target/extent-report/index.html`.

## Cách chạy trên Windows

Mở Command Prompt tại thư mục dự án và chạy `mvnw.cmd -Psmoke test`. Máy cần Chrome và ChromeDriver tương thích. Lệnh trên là cấu hình wrapper dành cho dự án; lần chạy được ghi nhận trong báo cáo này dùng Maven 3.9.11 cùng ChromeDriver đã có trong cache của môi trường kiểm thử.
