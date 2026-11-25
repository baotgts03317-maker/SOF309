# Minh chứng sử dụng AI — Y2: Kế hoạch và trường hợp kiểm thử

## Công cụ và phiên bản

- Công cụ: OpenAI Codex.
- Nhãn mô hình: GPT-6. Phiên làm việc không hiển thị mã bản dựng cụ thể.
- Ngày thực hiện: 12/11/2026.
- Mục đích: tạo bản nháp kế hoạch và trường hợp kiểm thử dựa trên quy tắc nghiệp vụ đã truy xuất; sau đó rà soát và chỉnh sửa.

## Ngữ cảnh truy xuất (RAG)

Nguồn kiến thức: `docs/knowledge/business-rules.md`, được đối chiếu với mô-đun xác thực biểu mẫu, quản trị sản phẩm, danh sách sản phẩm và giỏ hàng. Các quy tắc BR-01 đến BR-11 được đưa vào prompt để nội dung sinh ra bám theo ứng dụng, không tự giả định chức năng thanh toán hay backend.

## Prompt đã sử dụng

Prompt gốc được viết bằng tiếng Anh. Bản dịch tiếng Việt:

> Hãy soạn kế hoạch kiểm thử ngắn gọn và các trường hợp kiểm thử chi tiết cho ứng dụng web sinh viên. Chỉ dùng quy tắc nghiệp vụ được cung cấp; không tự thêm thanh toán, máy chủ, cơ sở dữ liệu hay vai trò. Bao quát luồng tích cực/tiêu cực, phân vùng tương đương, giá trị biên, bảng quyết định và chuyển trạng thái. Mỗi trường hợp gồm mã, chức năng, dữ liệu/thao tác, kết quả mong đợi, kỹ thuật và độ ưu tiên.

Ngữ cảnh được truy xuất: họ tên 2–30 ký tự; email đúng dạng cơ bản và tối đa 100 ký tự; mật khẩu 6–20 ký tự; xác nhận mật khẩu trùng; từ chối email trùng; đăng nhập chỉ thành công với tài khoản đã lưu; sản phẩm cần tên, giá dương, danh mục Snack/Bánh/Kẹo; CRUD lưu trong localStorage; giỏ hàng tính giá × số lượng; tìm kiếm không phân biệt hoa/thường; nội dung liên hệ dài 10–500 ký tự.

## Các phiên bản

### Bản AI tạo (v1)

Bản nháp bao quát đăng ký, đăng nhập, CRUD sản phẩm, lọc danh mục, giỏ hàng và liên hệ. Một số ca còn mô tả chung, chưa nêu rõ kỹ thuật thiết kế hoặc giới hạn localStorage.

### Bản đã rà soát/chỉnh sửa (v2)

Các tệp `docs/test-plan.md` và `docs/test-cases.md` đã được bổ sung mã ca ổn định, giá trị biên, chuyển trạng thái, độ ưu tiên, giới hạn phạm vi và điều kiện dữ liệu thử. Nội dung này được chuẩn bị thay sinh viên; sinh viên cần đọc và chỉnh theo cách hiểu của mình trước khi nộp.