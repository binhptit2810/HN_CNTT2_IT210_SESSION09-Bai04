package com.restaurant.session09bai04;

public class LogicCode {
}
/*
Phần 1 – Phân tích & Đề xuất 2 giải pháp
 Giải pháp 1: Dùng <input type="hidden">
Lưu dữ liệu từ bước trước vào các input ẩn
Mỗi lần submit => gửi lại toàn bộ dữ liệu về server
Server không giữ trạng thái

Giải pháp 2: Dùng @SessionAttributes
Lưu object form trên server (session)
Mỗi bước chỉ cập nhật thêm dữ liệu
Đến bước 3 => lấy toàn bộ dữ liệu → lưu DB

Phần 2 So sánh và lựa chọn giải pháp
Tiêu chí	                Hidden Input	            @SessionAttributes
Bảo mật	                Kém (F12 sửa được)	            Tốt hơn (lưu server)
Độ phức tạp	            Đơn giản	                    Trung bình
RAM Server	            Không tốn RAM	                Có thể phình RAM
Dễ quản lý dữ liệu	    Rối khi nhiều field	            Rõ ràng (object)


Kết luận
Chọn: @SessionAttributes
Lý do:
Dữ liệu không bị sửa bởi client
Quản lý form lớn (50 field) dễ hơn
Phù hợp hệ thống thật
 */