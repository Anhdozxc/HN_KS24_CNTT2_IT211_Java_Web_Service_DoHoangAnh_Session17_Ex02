# Phân tích lỗi JWT

## 1. Lỗi logic
Trong `JwtAuthenticationFilter`, đoạn `tokenProvider.validateToken(jwt, null)` là sai vì `validateToken` cần `UserDetails` để so sánh username.

Khi truyền `null`, hàm không thể kiểm tra đúng `username.equals(userDetails.getUsername())`, nên JWT hợp lệ vẫn bị xem là không hợp lệ và không set được `Authentication` vào `SecurityContextHolder`.

## 2. Cách sửa
- Lấy JWT từ header `Authorization`.
- Từ JWT, lấy ra `username`.
- Dùng `UserDetailsService` tải `UserDetails` theo `username`.
- Gọi `validateToken(jwt, userDetails)`.
- Nếu hợp lệ thì tạo `UsernamePasswordAuthenticationToken` và gán vào `SecurityContextHolder`.

## 3. Kết luận
Lỗi chính là truyền thiếu tham số cho `validateToken`. Phải tải `UserDetails` trước rồi mới xác thực token để Spring Security nhận diện đúng người dùng.

