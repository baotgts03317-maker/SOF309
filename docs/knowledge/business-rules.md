# Quy tắc nghiệp vụ Snacky (tài liệu tham chiếu RAG)

Quy tắc được trích từ các mô-đun xác thực biểu mẫu, quản trị sản phẩm và giỏ hàng trước khi tạo kế hoạch kiểm thử.

| Mã | Quy tắc |
|---|---|
| BR-01 | Họ tên bắt buộc, dài 2–30 ký tự sau khi bỏ khoảng trắng đầu/cuối. |
| BR-02 | Email bắt buộc, theo dạng cơ bản `local@domain.tld`, tối đa 100 ký tự. |
| BR-03 | Mật khẩu bắt buộc, dài 6–20 ký tự. |
| BR-04 | Mật khẩu xác nhận phải trùng chính xác. |
| BR-05 | Từ chối email đã đăng ký; đăng ký thành công lưu tài khoản để đăng nhập sau. |
| BR-06 | Chỉ cặp email/mật khẩu đã lưu đăng nhập được; thông tin sai không tạo phiên. |
| BR-07 | Sản phẩm cần tên, giá dương và danh mục Snack/Bánh/Kẹo; ảnh/mô tả tùy chọn. |
| BR-08 | CRUD sản phẩm lưu trong localStorage; sửa giữ mã, xóa loại bỏ sản phẩm. |
| BR-09 | Thêm món trùng tăng số lượng; tổng = giá × số lượng; giảm về 0 thì xóa món. |
| BR-10 | Tìm tên không phân biệt hoa/thường; có thể kết hợp danh mục và sắp xếp giá. |
| BR-11 | Họ tên liên hệ theo BR-01; nội dung bắt buộc, dài 10–500 ký tự. |

## Ghi chú truy xuất

Các quy tắc được đưa vào prompt tại `../ai/evidence-y2.md`. BR-05/06 mô tả chức năng tài khoản được bổ sung ở Y1 vì bản gốc chưa có.