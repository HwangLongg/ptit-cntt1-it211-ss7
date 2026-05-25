Client
↓
Controller Layer
↓
AOP Layer
├── Validate dữ liệu
├── Kiểm tra giao dịch lớn
├── Ghi log hệ thống
└── Ném exception
↓
Service Layer
└── Xử lý nghiệp vụ cốt lõi
↓
GlobalExceptionHandler
└── Convert Exception → JSON Response