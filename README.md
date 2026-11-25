# Snacky — Bài tập SOF309

Snacky là website cửa hàng bánh kẹo HTML/CSS/JavaScript được cung cấp trong ASM.rar. Bản này bổ sung đăng ký/đăng nhập mẫu và chức năng sửa sản phẩm để kiểm thử CRUD. Dữ liệu lưu trong localStorage của trình duyệt; đây chỉ là bản demo, không phải hệ thống xác thực an toàn.

## Chạy website

Mở PowerShell tại thư mục này và chạy:

```powershell
py -m http.server 8000
```

Mở `http://localhost:8000/index.html`.

## Chạy kiểm thử

Cần Java 21 trở lên, Maven 3.9 trở lên và Google Chrome. Selenium Manager tự tìm trình điều khiển phù hợp.

```powershell
mvn test
mvn -Psmoke test
```

Lệnh thứ nhất chạy toàn bộ kiểm thử luật nghiệp vụ Java và các luồng trình duyệt. Lệnh thứ hai chạy nhóm smoke đăng ký/đăng nhập/CRUD. Báo cáo HTML/XML nằm trong `target/`.

## Giới hạn

ASM.rar chỉ có HTML/CSS/JavaScript, không có controller Java, máy chủ hay cơ sở dữ liệu. JUnit kiểm tra bộ luật nghiệp vụ tham chiếu viết bằng Java; Selenium kiểm tra trực tiếp website. Hãy trình bày rõ giới hạn này khi bảo vệ.
