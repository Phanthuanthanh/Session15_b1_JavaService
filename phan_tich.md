# Phần 1: Phân tích logic

Mặc dù đã có Spring Security, tài khoản `user` bình thường vẫn truy cập được vào `/admin/orders` là do cấu hình ban đầu bị lỗi về mặt **thứ tự và thiếu quy tắc phân quyền (Role)**.

**Nguyên nhân gốc rễ:**
Trong đoạn code cấu hình cũ, phương thức `anyRequest().authenticated()` được khai báo ngay sau `permitAll("/")`.
Lệnh `authenticated()` chỉ có tác dụng kiểm tra xem người dùng **đã đăng nhập thành công hay chưa**, chứ không hề quan tâm người dùng đó mang vai trò (Role) gì. Vì vậy, khi tài khoản `user` đăng nhập hợp lệ, hệ thống coi như đã thỏa mãn điều kiện `authenticated()` và mở cửa cho phép truy cập vào mọi đường dẫn còn lại, bao gồm cả các trang nhạy cảm như `/admin/orders`.

**Cách khắc phục:**
Cần bổ sung quy tắc kiểm tra vai trò cụ thể `hasRole("ADMIN")` dành riêng cho nhóm đường dẫn `.requestMatchers("/admin/**")` và bắt buộc phải đặt nó lên trước quy tắc gom chung `anyRequest().authenticated()`.