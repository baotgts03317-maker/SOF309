# Kế hoạch kiểm thử

## Phạm vi

Kiểm tra đăng ký bệnh nhân, xử lý email trùng, mã hóa mật khẩu, đặt lịch khám, kiểm tra lịch quá khứ/trùng lịch và luồng quản trị người dùng trên giao diện. Selenium sử dụng dữ liệu giả lập; không dùng dữ liệu bệnh nhân thật.

## Bộ kiểm thử

| Mã | Cấp độ | Tiền điều kiện | Bước thực hiện | Kết quả mong đợi |
|---|---|---|---|---|
| UT-REG-01 | Đơn vị | Email chưa tồn tại | Gọi đăng ký với dữ liệu hợp lệ | Tạo user vai trò bệnh nhân, lưu mật khẩu đã mã hóa và tạo hồ sơ bệnh nhân |
| UT-REG-02 | Đơn vị | Email đã tồn tại | Gọi đăng ký lại email đó | Báo lỗi email trùng; không lưu user/hồ sơ mới |
| UT-APT-01 | Đơn vị | Bác sĩ, bệnh nhân tồn tại; ngày tương lai; không trùng | Đặt lịch | Lưu lịch trạng thái PENDING |
| UT-APT-02 | Đơn vị | Ngày đặt lịch trong quá khứ | Đặt lịch | Từ chối với BadRequestException; không lưu |
| UT-APT-03 | Đơn vị | Bác sĩ đã có lịch cùng ngày | Đặt lịch | Từ chối với AppointmentConflictException; không lưu |
| UI-REG-01 | Giao diện | Ứng dụng H2 và Chrome hoạt động | Đăng ký bằng email duy nhất | Chuyển đến trang đăng nhập |
| UI-AUTH-01 | Giao diện | Tài khoản bệnh nhân vừa đăng ký | Đăng nhập rồi đăng xuất | Mở được trang tổng quan bệnh nhân; kết thúc phiên đăng nhập |
| UI-ADM-01 | Giao diện | Tài khoản admin giả lập, bệnh nhân mới tạo | Mở quản lý người dùng, khóa rồi mở khóa | Trạng thái và nút thao tác đổi tương ứng |
| UI-ADM-02 | Giao diện | Cùng dữ liệu trên | Xóa bệnh nhân vừa tạo | Dòng người dùng biến mất khỏi danh sách |

## Tiêu chí đạt

Tất cả kiểm thử đơn vị phải thành công. Kiểm thử giao diện phải hoàn tất toàn bộ luồng đăng ký, đăng nhập và CRUD. CI lưu báo cáo Surefire, báo cáo Extent và stack trace nếu có lỗi. Nếu Chrome/ChromeDriver không khởi chạy được, ghi nhận là lỗi môi trường, không kết luận ca giao diện đạt.

## Thực thi

- Đầy đủ: `mvn test`
- Giao diện smoke: `mvn -Psmoke test`
- Báo cáo Extent: `target/extent-report/index.html`
- Báo cáo JUnit/Surefire: `target/surefire-reports/`
