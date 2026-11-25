# Biên bản chạy kiểm thử

Môi trường: Windows 11, Java 25.0.1, Maven 3.10.0, JUnit 6.1.3, Selenium 4.52.0 và Chrome.

| Lần chạy | Kết quả |
|---|---|
| Toàn bộ (`mvn test`) | 17 kiểm thử, 0 lỗi, 0 thất bại: 15 kiểm tra luật nghiệp vụ JUnit và 2 kịch bản Selenium. |
| Smoke (`mvn -Psmoke test`) | 2 kiểm thử, 0 lỗi, 0 thất bại: luật hợp lệ và luồng đăng ký/đăng nhập/CRUD. |

Có cảnh báo CDP không gây lỗi: Chrome dùng CDP 157, Selenium hỗ trợ gần nhất CDP 156. Các kiểm thử dùng WebDriver tiêu chuẩn và vẫn đạt. GitHub Actions được cấu hình tải báo cáo Extent HTML và Surefire XML.