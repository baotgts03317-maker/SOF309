# Kết quả chạy kiểm thử

Lệnh: `mvn test`

Môi trường: Java 25.0.1, Spring Boot 3.3.0, H2 test profile, Chrome headless.

| Bộ test | Số ca | Đạt | Lỗi |
|---|---:|---:|---:|
| Selenium giao diện | 1 | 1 | 0 |
| AppointmentServiceImplTest | 3 | 3 | 0 |
| UserServiceImplTest | 3 | 3 | 0 |
| **Tổng** | **7** | **7** | **0** |

Báo cáo chi tiết Extent: `extent-report.html`. Báo cáo JUnit/Surefire được Maven tạo trong `target/surefire-reports/`.
