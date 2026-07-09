# Ứng dụng Đếm Tần Suất Từ - Java

Thành phần này thuộc Bài thực hành Lab 1 - Môn Công nghệ phần mềm. Chương trình sử dụng ngôn ngữ Java (áp dụng Stream API và cấu trúc dữ liệu tối ưu) để xử lý file dữ liệu lớn, tính toán tần suất từ và xuất ra Top 10 từ phổ biến nhất.

## Yêu cầu hệ thống
* Java Development Kit (JDK) 17 trở lên

## Hướng dẫn khởi chạy

Bước 1: Biên dịch mã nguồn thành file .class**
```bash
javac WordFreq.java
Bước 2: Chạy chương trình kèm đường dẫn file dữ liệu
java WordFreq <đường_dẫn_đến_file_input>
Ví dụ chạy thực tế với file test:

Bash
java WordFreq ../input.txt

Sau khi dán xong, file của bạn sẽ có tổng cộng khoảng 22-25 dòng. Bạn nhấn **`Ctrl + S`*