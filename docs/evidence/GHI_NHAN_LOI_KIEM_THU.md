# Ghi nhận lỗi và khắc phục

## Lỗi gặp khi khởi tạo kiểm thử H2

```text
org.h2.jdbc.JdbcSQLSyntaxErrorException:
Syntax error in SQL statement "insert into users (...) values (...) returning id"
```

## Nguyên nhân

Ứng dụng đặt PostgreSQL dialect trong cấu hình chính. Cấu hình test H2 ban đầu chưa ghi đè thuộc tính Hibernate dialect nên Hibernate phát sinh cú pháp `returning id` không phù hợp với H2.

## Cách khắc phục và xác minh

Khai báo H2 dialect trong `src/test/resources/application-test.properties`. Chạy lại toàn bộ `mvn test`; sau đó 7 test hoàn tất, 0 thất bại, 0 lỗi. Báo cáo Surefire và Extent đi kèm gói nộp.
