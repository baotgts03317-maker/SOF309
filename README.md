# Hệ thống quản lý bệnh viện

## Y1 — Chạy ứng dụng

Ứng dụng dùng Java 17, Spring Boot, Thymeleaf và PostgreSQL. Tạo cơ sở dữ liệu PostgreSQL tên `hospitaldb`, sao chép `.env.example` thành `.env` và đặt các biến môi trường `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `FILE_UPLOAD_DIR` trong cấu hình chạy. Không đưa mật khẩu thật lên Git.

Trên Windows, mở Command Prompt tại thư mục dự án và chạy `mvnw.cmd spring-boot:run`. Maven Wrapper sẽ tự tải Maven ở lần đầu, nên không cần cài lệnh `mvn` toàn máy. Mở `http://localhost:8081`. Đăng ký tài khoản bệnh nhân tại `/register`; tài khoản quản trị phải được tạo trong môi trường phát triển riêng. Không có tài khoản mẫu hoặc dữ liệu bệnh nhân thật được đóng gói.

## Y2 — Kế hoạch và ca kiểm thử

Mở [bảng Excel Test Plan và Test Cases](docs/Y2_Test_Cases.xlsx) để xem phạm vi và 65 ca kiểm thử. [Tài liệu ghi Prompt, các phiên bản AI và bản đã chỉnh sửa](docs/Y2_AI_Prompt_Versions.docx) được lưu riêng. Quy tắc nghiệp vụ được đối chiếu với mã nguồn và test hiện có; workbook phân biệt ca đã có script với ca mới là thiết kế.

## Y3 — Kiểm thử đơn vị

`mvnw.cmd test` chạy kiểm thử dịch vụ đăng ký và đặt lịch với Mockito. Các kiểm thử không cần kết nối cơ sở dữ liệu sản xuất.

## Y4 — Kiểm thử giao diện Selenium

Máy chạy cần Google Chrome và ChromeDriver tương thích. Lệnh `mvnw.cmd -Psmoke test` chạy ca giao diện: đăng ký bệnh nhân, đăng nhập bệnh nhân, đăng nhập quản trị, khóa/mở khóa và xóa tài khoản bệnh nhân giả lập. Kiểm thử dùng cơ sở dữ liệu H2 riêng và tài khoản dữ liệu tổng hợp. Xem [kết quả chạy Y4](docs/evidence/KET_QUA_Y4_SELENIUM.md).

## Y5 — GitHub Actions và báo cáo

Workflow `.github/workflows/tests.yml` chạy kiểm thử khi push, pull request hoặc chạy thủ công. Job đầy đủ chạy JUnit; job smoke chạy Selenium; cả hai lưu báo cáo Surefire và Extent dưới dạng artifact. Báo cáo Extent nằm tại `target/extent-report/index.html` sau khi chạy test.

## Y6 — Bằng chứng AI và đánh giá

Xem [Ghi nhận sử dụng AI/RAG](docs/GHI_NHAN_AI_RAG.md) và [minh chứng AI theo 5 giai đoạn Y6](docs/evidence/Y6_AI_EVIDENCE.md). Tài liệu Y6 ghi prompt, đối chiếu bản AI với code cuối, phân tích debug, workflow và quyết định review. Báo cáo JUnit/Selenium được lưu cùng artifact của GitHub Actions.
