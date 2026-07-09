import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class WordFreq {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Sử dụng: java WordFreq <path_to_input_file>");
            return;
        }

        try {
            // Đọc file theo dạng stream từng dòng để tối ưu bộ nhớ
            Map<String, Long> counts = Files.lines(Paths.get(args[0]))
                .flatMap(line -> Arrays.stream(line.toLowerCase().split("[^a-z]+")))
                .filter(w -> !w.isEmpty())
                .collect(Collectors.groupingBy(w -> w, Collectors.counting()));

            // Sắp xếp và in ra top 10 từ xuất hiện nhiều nhất
            counts.entrySet().stream()
                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                .limit(10)
                .forEach(e -> System.out.printf("%-12s %d%n", e.getKey(), e.getValue()));

        } catch (Exception e) {
            System.err.println("Đã xảy ra lỗi khi xử lý file: " + e.getMessage());
        }
    }
}