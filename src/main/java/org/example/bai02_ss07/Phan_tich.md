# PHÂN TÍCH BÀI 2 - CHẶN HÀNH ĐỘNG BẰNG NGOẠI LỆ

## Vấn đề hiện tại

Aspect chỉ dùng:

System.out.println(...)

để in cảnh báo khi user không có quyền.

Tuy nhiên việc in log KHÔNG làm dừng chương trình.

Sau khi @Before Advice chạy xong, Spring AOP vẫn tiếp tục gọi phương thức gốc.

Do đó method addProduct() vẫn được thực thi thành công.

---

## Tại sao phải throw Exception?

Để ngắt luồng thực thi ngay lập tức, Aspect phải ném ra Exception.

Khi Exception được throw:

- Luồng chạy bị dừng
- Method gốc sẽ không được gọi
- Hệ thống đảm bảo tính bảo mật

---

## Giải pháp
Sử dụng:throw new RuntimeException(...) hoặc:AccessDeniedException trong @Before Advice để chặn truy cập trái phép.