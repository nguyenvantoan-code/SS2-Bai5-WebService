PHẦN 1 – PHÂN TÍCH LOGIC WEB SERVICE “THẦN ĐÈN”
1. Ý tưởng hệ thống

Web Service “Thần đèn” sẽ cho phép người dùng thực hiện tối đa 3 điều ước.

Mỗi điều ước tương ứng với 1 API endpoint khác nhau.

Sau khi sử dụng hết 3 lượt:

mọi request tiếp theo sẽ bị từ chối
trả về lỗi 403 Forbidden

Ngoài ra:

hệ thống phải lưu lịch sử điều ước
xử lý lỗi dữ liệu không hợp lệ
phản hồi JSON rõ ràng
2. Thiết kế API Endpoints
   Chức năng	HTTP Method	Endpoint	Mô tả
   Điều ước 1 – nhận câu chúc may mắn	GET	/wish/lucky	Trả về câu chúc ngẫu nhiên
   Điều ước 2 – tạo kho báu	POST	/wish/treasure	Tạo kho báu mới
   Điều ước 3 – thay đổi vận mệnh	PUT	/wish/fate/{id}	Thay đổi trạng thái
   Xem lịch sử điều ước	GET	/wish/history	Xem toàn bộ lịch sử
3. HTTP Status Codes sử dụng
   Thành công
   Status	Ý nghĩa
   200 OK	Request thành công
   201 Created	Tạo mới thành công
   Lỗi nghiệp vụ
   Status	Trường hợp
   403 Forbidden	Hết lượt ước
   400 Bad Request	Dữ liệu không hợp lệ
   404 Not Found	Không tìm thấy dữ liệu
   500 Internal Server Error	Lỗi hệ thống
4. Ví dụ lỗi nghiệp vụ
   Hết lượt ước

Response:

{
"message": "Thần đèn đã hết lượt ước!"
}

HTTP Status:

403 Forbidden
Điều ước không hợp lệ

Ví dụ:
Người dùng muốn:

"Tôi muốn có 1 tỷ đô"

Thần đèn từ chối:

{
"message": "Điều ước này không hợp lệ. Thần đèn chỉ có thể giúp bạn tìm cơ hội tốt hơn."
}

HTTP Status:

400 Bad Request
5. Lưu lịch sử điều ước

Có thể dùng:

List<String> history = new ArrayList<>();

Mỗi lần request:

thêm thông tin vào history
gồm:
thời gian
endpoint
kết quả thành công/thất bại

Ví dụ:

history.add("GET /wish/lucky - SUCCESS");