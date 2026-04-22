# Phân tích Thiết kế Giao diện: Copy-Paste vs Layout Dialect

Tài liệu này đánh giá sự đánh đổi (trade-offs) giữa hai phương pháp xây dựng giao diện trong hệ thống Spring MVC & Thymeleaf, đồng thời hướng dẫn triển khai chuẩn cấu trúc kế thừa giao diện.

## 1. Bảng so sánh phương pháp (Trade-off Analysis)

| Tiêu chí | Cách A: Copy-paste (Mã nguồn lặp lại) | Cách B: Dùng `layout:decorate` (Kế thừa giao diện) |
| :--- | :--- | :--- |
| **Bản chất** | Lặp lại mã nguồn Header/Footer ở mọi file `.html`. | Định nghĩa Header/Footer 1 lần ở file gốc, các file con "gọi" lại. |
| **Ưu điểm** | - Dễ hiểu cho người mới bắt đầu.<br>- Không cần cài đặt thêm thư viện (dependency).<br>- Không tốn thời gian cấu hình Java Bean. | - Tuân thủ nguyên tắc **DRY** (Don't Repeat Yourself).<br>- **Bảo trì cực nhàn**: Chỉ cần sửa Header 1 lần, 100 trang tự động cập nhật.<br>- File code trang con rất ngắn gọn, chỉ tập trung vào nội dung chính. |
| **Nhược điểm** | - **Bảo trì ác mộng**: Nếu nhà hàng đổi Logo, phải mở từng file (Danh sách, Chi tiết,...) để sửa.<br>- Dễ phát sinh lỗi do sửa sót file.<br>- Phình to dung lượng mã nguồn vô ích. | - Tốn thêm công sức thiết lập ban đầu (Thêm Dependency, cấu hình Bean).<br>- Có đường cong học tập (Learning curve) cho người mới.<br>- Tốn một chút xíu tài nguyên server để "ráp" file gốc và file con lại với nhau (Render Overhead). |
| **Khuyên dùng** | Các trang đích (Landing Page) hoàn toàn độc lập, khác biệt hẳn về thiết kế. | Các hệ thống Web (Dashboard, E-commerce, Quản lý) có khung giao diện đồng nhất. |

---

## 2. Triển khai Kỹ thuật (Cách B)

### File 1: `layout.html` (Khung xương chính)
File này sẽ chứa Header, Footer, thư viện CSS/JS dùng chung và chừa lại một "lỗ hổng" (fragment) để các trang con điền nội dung vào.
*Vị trí thông thường: `/WEB-INF/templates/layout/layout.html`*

```html
<!DOCTYPE html>
<html xmlns:th="[http://www.thymeleaf.org](http://www.thymeleaf.org)"
      xmlns:layout="[http://www.ultraq.net.nz/thymeleaf/layout](http://www.ultraq.net.nz/thymeleaf/layout)">
<head>
    <meta charset="UTF-8">
    <title layout:fragment="title">Hệ thống Nhà Hàng</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 0; }
        header { background: #333; color: gold; padding: 15px; text-align: center; }
        footer { background: #222; color: white; padding: 10px; text-align: center; margin-top: 20px;}
        main { padding: 20px; min-height: 400px; }
    </style>
</head>
<body>

    <header>
        <h1>🍔 My Restaurant Logo</h1>
        <nav>
            <a th:href="@{/menu}" style="color:white;">Thực Đơn</a> | 
            <a th:href="@{/contact}" style="color:white;">Liên Hệ</a>
        </nav>
    </header>

    <main layout:fragment="content">
        </main>

    <footer>
        <p>Thông tin liên hệ: 123 Đường Ẩm Thực, Quận 1 | Hotline: 1900 1000</p>
    </footer>

</body>
</html>