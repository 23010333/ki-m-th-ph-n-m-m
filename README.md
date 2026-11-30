# Kiểm thử phần mềm – JUnit Coverage

Bài tập Java minh họa vòng lặp, câu lệnh rẽ nhánh và kiểm thử JUnit 5.

## Chương trình

Phương thức `ScoreAnalyzer.countPassing(int[] scores)` đếm số điểm đạt (điểm từ 50 trở lên).

- Có vòng lặp `for` để duyệt mảng.
- Có rẽ nhánh `if` để kiểm tra điểm đạt.
- Từ chối mảng `null` và mảng có hơn 2 phần tử để giới hạn miền đầu vào, giúp liệt kê hữu hạn các đường đi điều khiển.

## Chạy chương trình

Yêu cầu Java 17 trở lên:

```bash
javac -d out src/main/java/vn/edu/demo/ScoreAnalyzer.java
java -cp out vn.edu.demo.ScoreAnalyzer
```

Kết quả dự kiến:

```
Number of passing scores: 1
```

## Chạy kiểm thử

Dự án dùng Maven và JUnit 5:

```bash
mvn test
```

Các test sẽ được bổ sung lần lượt theo hai issue: Statement Coverage và Path Coverage.