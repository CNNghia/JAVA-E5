# Database Setup Instructions

## Yêu cầu
- MySQL Server 5.7+ hoặc MySQL 8.0+
- MySQL Workbench hoặc command line MySQL client

## Các bước setup

1. **Mở MySQL và chạy script init.sql**
   ```sql
   source database/init.sql
   ```
   Hoặc copy nội dung file `init.sql` và chạy trong MySQL Workbench

2. **Kiểm tra database đã được tạo**
   ```sql
   SHOW DATABASES;
   USE summ2025productinventorydb;
   SHOW TABLES;
   ```

3. **Kiểm tra dữ liệu mẫu**
   ```sql
   SELECT * FROM SystemAccounts;
   SELECT * FROM Category;
   SELECT * FROM Product;
   ```

## Thông tin đăng nhập mẫu

| Email | Password | Role |
|-------|----------|------|
| admin@system.com | 123456 | admin |
| manager@system.com | 123456 | manager |
| analyst@system.com | 123456 | analyst |

## Lưu ý
- Password đã được hash bằng BCrypt
- Nếu muốn tạo password hash mới, sử dụng PasswordEncoder trong Spring Boot application
