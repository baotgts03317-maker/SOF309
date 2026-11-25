# Minh chứng sử dụng AI — Y6: Các giai đoạn thực hiện

## Page Object và kịch bản Selenium

- Công cụ/mô hình: OpenAI Codex, nhãn GPT-6 (phiên làm việc không hiển thị mã bản dựng), ngày 12/11/2026.
- Prompt gốc viết bằng tiếng Anh. Bản dịch: “Dựa trên quy tắc Snacky và các trang HTML/JavaScript được cung cấp, tạo Page Object Java cho đăng ký, đăng nhập, quản trị sản phẩm và giỏ hàng. Viết kịch bản JUnit/Selenium cho đăng ký/đăng nhập thành công, CRUD sản phẩm và thay đổi số lượng/tổng giỏ hàng. Dùng ID hoặc thuộc tính dữ liệu hiện có làm bộ chọn, xóa localStorage giữa các kịch bản, không tự thêm thanh toán hay backend.”
- Bản AI tạo: một lớp kiểm thử thao tác trực tiếp các trang, chưa tách Page Object.
- Bản chỉnh sửa: các lớp RegisterPage, LoginPage, AdminPage, CartPage được tách trong `src/test/java/edu/sof309/snacky/pages/`; `SnackyUiTest` phối hợp các lớp đó, tạo email thử duy nhất và xóa dữ liệu trình duyệt giữa các ca. Thuộc tính `data-action` được thêm cho nút sửa/xóa sản phẩm.

## Phân tích lỗi và gỡ lỗi

- Lần chạy lỗi: `mvn -Psmoke test` trong môi trường bị giới hạn quyền đọc.
- Trích đoạn stack trace: `java.nio.file.AccessDeniedException: ...\\ASM-source\\ASM`, tại `WindowsPath.toRealPath` và `SnackyUiTest.startStaticServer(SnackyUiTest.java:40)`.
- Phân tích của AI: lỗi xảy ra trước khi chạy kịch bản trình duyệt, khi xác định thư mục gốc của website. Đây là vấn đề quyền truy cập môi trường, không phải lỗi chức năng Snacky.
- Cách xử lý/kết quả: chạy lại nhóm smoke với quyền đọc thư mục dự án; cả 2 kiểm thử đều đạt. Không cần sửa mã ứng dụng vì lỗi thuộc môi trường chạy.
- Cảnh báo riêng: Chrome dùng CDP 157 còn Selenium 4.52.0 hỗ trợ gần nhất CDP 156. Các ca chỉ dùng WebDriver tiêu chuẩn và đều đạt.

## GitHub Actions

- Prompt gốc tiếng Anh; bản dịch: “Tạo workflow GitHub Actions chạy toàn bộ JUnit/Selenium khi push và pull request, cho phép chọn nhóm smoke khi chạy thủ công, đồng thời tải báo cáo Extent HTML và Surefire XML kể cả khi kiểm thử lỗi.”
- Bản AI tạo: một workflow chạy bộ kiểm thử rồi tải báo cáo.
- Bản chỉnh sửa: `.github/workflows/ci.yml` chọn profile smoke khi người dùng chạy thủ công với nhóm `smoke`; push, pull request và chạy thủ công nhóm đầy đủ sẽ chạy toàn bộ. Bước tải báo cáo dùng `always()` để vẫn lưu báo cáo khi kiểm thử thất bại.

## Quyết định khi rà soát mã

| Đề xuất của AI | Quyết định | Lý do |
|---|---|---|
| Chuyển website thành Spring Boot và thêm cơ sở dữ liệu | Chưa thực hiện | ASM.rar là website tĩnh; viết lại toàn bộ vượt phạm vi tập trung kiểm thử và thay đổi đáng kể dự án ban đầu. |
| Bổ sung sửa sản phẩm để có đủ CRUD | Chấp nhận | Trang quản trị ban đầu chỉ có thêm/xem/xóa; Y4 yêu cầu kiểm thử CRUD. |
| Dùng localStorage cho tài khoản demo | Chấp nhận có giới hạn | Phù hợp cấu trúc website tĩnh và kiểm thử cục bộ; không an toàn cho xác thực thật. |
| Dùng ID/thuộc tính dữ liệu ổn định cho Selenium | Chấp nhận | Giúp bộ chọn ít phụ thuộc cách trình bày giao diện. |