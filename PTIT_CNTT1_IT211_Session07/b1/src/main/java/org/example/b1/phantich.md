

Việc chèn code đo thời gian bằng `System.currentTimeMillis()` vào từng phương thức vi phạm các nguyên tắc thiết kế sau:

Theo nguyên tắc SRP, một class chỉ nên có một lý do để thay đổi.

Hiện tại `TransactionService` vừa:
- Xử lý nghiệp vụ giao dịch
- Vừa xử lý logging hiệu năng

=> Class đang mang nhiều trách nhiệm khác nhau.

Logic nghiệp vụ và logic logging bị trộn lẫn trong cùng một phương thức:
long startTime = System.currentTimeMillis();
...
long endTime = System.currentTimeMillis();
System.out.println(...);