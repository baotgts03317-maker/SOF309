# Ghi nhận AI và RAG

## Mục tiêu

AI hỗ trợ chuyển quy tắc đã có trong mã nguồn thành ca kiểm thử. Tài liệu này ghi rõ nguồn truy xuất và cách xác minh; không dùng AI để tạo dữ liệu bệnh nhân hay khẳng định quy tắc chưa có trong dự án.

## Tài liệu truy xuất

- `src/main/java/com/hospital/service/impl/UserServiceImpl.java`: đăng ký từ chối email đã tồn tại; mã hóa mật khẩu; tạo user vai trò bệnh nhân và hồ sơ bệnh nhân.
- `src/main/java/com/hospital/service/impl/AppointmentServiceImpl.java`: không nhận lịch trong quá khứ; chặn lịch trùng bác sĩ/ngày; lịch mới có trạng thái PENDING; điều kiện xác nhận/hoàn thành/hủy.
- `src/main/java/com/hospital/dto/RegisterDTO.java` và `AppointmentCreateDTO.java`: trường đầu vào/giới hạn validation.
- `src/main/java/com/hospital/controller/AdminController.java` và `src/main/resources/templates/admin/users.html`: thao tác quản trị người dùng qua giao diện.

## Prompt và kết quả được rà soát

**Prompt thiết kế test:** “Dựa trên service đăng ký và đặt lịch được cung cấp, liệt kê điều kiện hợp lệ, lỗi và kết quả mong đợi. Chỉ dùng quy tắc hiện diện trong mã; nêu file và phương thức làm căn cứ.”

**Kết quả được giữ:** test đăng ký thành công/email trùng; đặt lịch ngày tương lai, ngày quá khứ và lịch trùng. Mỗi kết quả được đối chiếu lại với service rồi hiện thực thành test Mockito trong `src/test/java/com/hospital/service/impl/`.

**Prompt thiết kế Selenium:** “Tạo kịch bản giao diện cho đăng ký bệnh nhân, đăng nhập, và thao tác quản trị khóa/mở khóa/xóa user. Dữ liệu phải tổng hợp, mỗi lần chạy dùng email duy nhất, không gọi cơ sở dữ liệu ngoài.”

**Kết quả được giữ:** luồng Selenium trong `HospitalUiSmokeTest` dùng email ngẫu nhiên `example.test`, H2 test profile, tài khoản quản trị tổng hợp được băm mật khẩu lúc khởi tạo và trình duyệt headless. Locator và thao tác được đóng gói theo Page Object trong `src/test/java/com/hospital/pages/` (`RegistrationPage`, `LoginPage`, `AdminUsersPage`); test chỉ điều phối các trang.

## Rà soát và giới hạn

Các test xác minh hành vi hiện có, không suy rộng thêm điều kiện nghiệp vụ. Quy tắc trùng lịch theo code hiện chỉ so sánh bác sĩ và ngày, không so sánh giờ; bộ test phản ánh đúng hành vi này. Không có dữ liệu production, API bên ngoài hoặc thông tin đăng nhập thật trong test. Khi test thất bại, xem stack trace ở Surefire và artifact CI trước khi sửa; không coi gợi ý AI là bằng chứng chạy thành công.

## Quyết định review mã

- Giữ cấu hình kết nối DB qua biến môi trường, không hardcode thông tin truy cập.
- Dùng H2 cho test tích hợp và dữ liệu giả lập để cô lập khỏi DB thật.
- Dùng hộp thoại xác nhận chuẩn của trình duyệt để test không phụ thuộc CDN ngoài.
- Validator xác nhận mật khẩu chỉ hợp lệ khi trường mật khẩu không null và khớp xác nhận.
