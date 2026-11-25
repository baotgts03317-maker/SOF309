# Kế hoạch kiểm thử Snacky

## Phạm vi

Kiểm tra đăng ký, đăng nhập, quản trị sản phẩm (thêm, xem, sửa, xóa), tìm kiếm/lọc/sắp xếp và giỏ hàng.

## Cách tiếp cận

- Phân vùng tương đương và giá trị biên cho dữ liệu biểu mẫu.
- Bảng quyết định cho đăng nhập, danh mục và bộ lọc.
- Kiểm tra chuyển trạng thái của đăng ký/đăng nhập và giỏ hàng.
- JUnit 6 kiểm tra luật nghiệp vụ Java; Selenium WebDriver kiểm tra luồng trình duyệt.
- Chạy nhóm smoke theo yêu cầu; chạy toàn bộ khi push hoặc tạo pull request.

## Dữ liệu và môi trường

Dùng email thử miền `@example.test` và tên sản phẩm giả lập. Website lưu dữ liệu trong localStorage; mỗi kịch bản tự xóa dữ liệu thử. Không dùng tài khoản thật hay thanh toán.

## Điều kiện và giới hạn

Cần mã nguồn, Java 17 trở lên; chỉ kiểm tra Chrome. ASM.rar chỉ có HTML/CSS/JavaScript, không có controller Java, máy chủ hoặc cơ sở dữ liệu. JUnit kiểm tra bộ luật nghiệp vụ tham chiếu; Selenium kiểm tra website thật. Mật khẩu localStorage chỉ phù hợp bản demo.