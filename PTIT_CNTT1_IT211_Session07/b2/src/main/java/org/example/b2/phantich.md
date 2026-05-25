# Phân tích lỗi logic trong @Before Advice

Trong Spring AOP, `@Before` Advice được thực thi trước phương thức gốc.

Tuy nhiên, nếu bên trong Advice chỉ dùng:

```java
System.out.println("TRUY CẬP BỊ TỪ CHỐI");