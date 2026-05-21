Việc chèn mã nguồn tính thời gian thủ công bằng System.currentTimeMillis() trực tiếp vào trong các phương thức nghiệp vụ đã vi phạm nghiêm trọng các nguyên tắc thiết kế phần mềm cốt lõi sau:

Vi phạm nguyên tắc Đơn nhiệm (Single Responsibility Principle - SRP):

Lý thuyết: Một lớp hay phương thức chỉ nên giữ một trách nhiệm duy nhất và chỉ có một lý do duy nhất để thay đổi.

Thực tế trong bài: Lớp TransactionService đảm nhận logic nghiệp vụ lõi (xử lý thanh toán). Việc bắt nó kiêm nhiệm thêm chức năng hạ tầng kỹ thuật (đo thời gian chạy, ghi log) làm phá vỡ SRP. Khi cần đổi cách log hoặc cấu trúc log, ta lại phải chỉnh sửa lớp nghiệp vụ này.

Vi phạm nguyên tắc Đóng/Mở (Open/Closed Principle - OCP):

Lý thuyết: Thành phần phần mềm nên mở rộng cho việc phát triển thêm (Open for extension) nhưng đóng lại đối với hành vi chỉnh sửa trực tiếp (Closed for modification).

Thực tế trong bài: Mỗi khi muốn bật/tắt tính năng đo hiệu năng hoặc thêm một hàm mới vào hệ thống, lập trình viên buộc phải chỉnh sửa trực tiếp mã nguồn của phương thức đó. Điều này rất dễ gây lỗi (bug) cho những phần nghiệp vụ đang chạy ổn định.

Gây ra hiện tượng Lặp mã & Đan xen mã (Code Scattering & Code Tangling):

Code Tangling (Đan xen mã): Mã nghiệp vụ trộn lẫn với mã đo đạc, khiến mã nguồn rối rắm, cực kỳ khó đọc và khó bảo trì (Clean Code).

Code Scattering (Tản mác mã): Đoạn mã ghi nhận thời gian bắt đầu, kết thúc và in ra màn hình bị sao chép lặp đi lặp lại ở mọi phương thức trong toàn bộ gói service, dẫn đến dư thừa mã (Code Duplication).