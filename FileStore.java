import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStore {
    public static <T> void writeLines(String filename, List<T> items, LineMapper<T> mapper) {
        try (PrintWriter out = new PrintWriter(new FileWriter(filename))) {
            for (T t : items) out.println(mapper.map(t));
            System.out.println(">> Lưu file: " + filename + " OK");
        } catch (IOException e) {
            System.out.println(">> Lỗi ghi file " + filename + ": " + e.getMessage());
        }
    }

    public static <T> List<T> readLines(String filename, LineParser<T> parser) {
        List<T> rs = new ArrayList<>();
        File f = new File(filename);
        if (!f.exists()) return rs; // file chưa có → danh sách rỗng
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                T t = parser.parse(line);
                if (t != null) rs.add(t);
            }
            System.out.println(">> Đọc file: " + filename + " OK");
        } catch (IOException e) {
            System.out.println(">> Lỗi đọc file " + filename + ": " + e.getMessage());
        }
        return rs;
    }

    public interface LineMapper<T> { String map(T t); }
    public interface LineParser<T> { T parse(String line); }
}
