
1. Input / Output

Input

Các hàm giao dịch nhận thêm tham số OTP:

withdraw(double amount, String otp)

transfer(String toUser, double amount, String otp)

OTP có thể:

Hợp lệ

Sai

null

Chuỗi rỗng

2. Output

Nếu OTP hợp lệ

Cho phép thực thi business logic:

"Rút tiền thành công"

"Chuyển khoản thành công"

Nếu OTP không hợp lệ

Ném exception:

"OTP không hợp lệ"

Nếu OTP null hoặc rỗng

Ném exception:

"OTP không được để trống"

3. Vì sao Custom Annotation tối ưu hơn Pointcut theo tên hàm?

Cách cũ: Quét theo tên hàm

Ví dụ:

execution(* *..withdraw(..)) || execution(* *..transfer(..))

Nhược điểm:

Phụ thuộc tên method

Đổi tên method sẽ lỗi

Khó mở rộng

Phải sửa Aspect khi thêm giao dịch mới

Dễ bỏ sót bảo mật

Ví dụ:

addMoney()

payment()

refund()

Có thể quên thêm vào pointcut.

Cách dùng Custom Annotation

Ví dụ:

@RequiresOTP
public String withdraw(...)

Ưu điểm:

Rõ nghĩa nghiệp vụ

Không phụ thuộc tên hàm

Dễ mở rộng

Chỉ cần thêm annotation là tự được bảo vệ

Tách biệt security và business logic

Giảm lặp code

Dễ maintain

4. Kết luận

Custom Annotation là giải pháp tốt hơn vì:

Declarative Security

Clean Code

Dễ mở rộng hệ thống

Tránh copy-paste logic OTP

Tăng tính bảo trì