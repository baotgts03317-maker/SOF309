# Các trường hợp kiểm thử Snacky

| Mã | Chức năng | Dữ liệu / thao tác | Kết quả mong đợi | Kỹ thuật | Ưu tiên |
|---|---|---|---|---|---|
| TC-REG-01 | Đăng ký | Dữ liệu hợp lệ, email mới | Lưu tài khoản, báo thành công, xóa biểu mẫu | Phân vùng tương đương | Cao |
| TC-REG-02 | Biên họ tên | Độ dài 1, 2, 30, 31 | Từ chối 1/31; nhận 2/30 | Giá trị biên | Cao |
| TC-REG-03 | Email | Hợp lệ, sai định dạng, quá 100 ký tự | Chỉ nhận email hợp lệ tối đa 100 ký tự | Phân vùng + giá trị biên | Cao |
| TC-REG-04 | Biên mật khẩu | Độ dài 5, 6, 20, 21 | Từ chối 5/21; nhận 6/20 | Giá trị biên | Cao |
| TC-REG-05 | Xác nhận mật khẩu | Trùng/không trùng | Chỉ chấp nhận giá trị trùng | Phân vùng tương đương | Cao |
| TC-REG-06 | Email trùng | Đăng ký hai lần cùng email | Lần hai bị từ chối | Chuyển trạng thái | Cao |
| TC-LOG-01 | Đăng nhập | Email đã đăng ký, mật khẩu đúng | Báo thành công, tạo phiên | Bảng quyết định | Cao |
| TC-LOG-02 | Đăng nhập | Email lạ hoặc mật khẩu sai | Báo lỗi, không tạo phiên | Bảng quyết định | Cao |
| TC-PROD-01 | Thêm sản phẩm | Tên, giá dương, danh mục hợp lệ | Sản phẩm xuất hiện | Luồng tích cực | Cao |
| TC-PROD-02 | Kiểm tra sản phẩm | Tên trống, giá ≤ 0, thiếu danh mục | Không lưu sản phẩm | Giá trị biên / kiểm thử âm | Cao |
| TC-PROD-03 | Sửa sản phẩm | Sửa sản phẩm có sẵn | Lưu dữ liệu mới, giữ nguyên mã | Chuyển trạng thái | Cao |
| TC-PROD-04 | Xóa sản phẩm | Xác nhận xóa | Sản phẩm bị loại khỏi danh sách và dữ liệu lưu | Chuyển trạng thái | Cao |
| TC-FLT-01 | Tìm/lọc/sắp xếp | Từ khóa, danh mục, thứ tự giá | Kết quả và thứ tự giá chính xác | Bảng quyết định | Vừa |
| TC-CART-01 | Thêm/tăng giỏ | Thêm hai lần rồi tăng một lần | Số lượng 3; tổng = giá × 3 | Chuyển trạng thái | Cao |
| TC-CART-02 | Giảm/xóa giỏ | Giảm về 0 rồi xóa | Món biến mất; tổng cập nhật | Giá trị biên / chuyển trạng thái | Cao |
| TC-CON-01 | Liên hệ | Nội dung 9, 10, 500, 501 ký tự | Từ chối 9/501; nhận 10/500 | Giá trị biên | Vừa |