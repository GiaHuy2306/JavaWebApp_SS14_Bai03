### 1. Dữ liệu vào và kết quả mong đợi

**Dữ liệu vào:**
- Mã sản phẩm (productId)
- Số lượng cần mua (quantity)
- Thông tin khách hàng

**Kết quả mong đợi:**
- Nếu còn đủ hàng: tạo đơn hàng thành công và giảm số lượng tồn kho
- Nếu không đủ hàng: không tạo đơn và trả về thông báo "Hết hàng"
- Nếu xảy ra tranh chấp: không tạo đơn và thông báo hệ thống bận


### 2. Đề xuất giải pháp

Sử dụng khóa bi quan (Pessimistic Write Lock) để khóa bản ghi sản phẩm ngay khi đọc dữ liệu trong giao dịch. Khi một giao dịch đang xử lý, các giao dịch khác phải chờ cho đến khi giao dịch hiện tại hoàn tất. Cách này đảm bảo không có hai giao dịch cùng lúc đọc và cập nhật một giá trị tồn kho, từ đó ngăn chặn việc bán vượt số lượng.

### 3. Thiết kế các bước xử lý

1. Bắt đầu giao dịch
2. Lấy thông tin sản phẩm với cơ chế khóa ghi
3. Kiểm tra sản phẩm có tồn tại hay không
4. Kiểm tra số lượng tồn kho
5. Nếu không đủ hàng:
    - Dừng xử lý
    - Trả về thông báo "Hết hàng"
6. Nếu đủ hàng:
    - Giảm số lượng tồn kho
    - Tạo đơn hàng
7. Lưu thay đổi
8. Xác nhận giao dịch
9. Nếu có lỗi:
    - Hủy giao dịch
    - Trả về thông báo "Hệ thống đang bận, vui lòng thử lại sau"  