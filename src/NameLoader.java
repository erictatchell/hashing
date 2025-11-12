import java.nio.file.*;
import java.util.*;
import java.io.*;

public class NameLoader {
    public static List<String> loadLines(String path) throws IOException {
        List<String> out = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(Path.of(path))) {
            for (String s; (s = br.readLine()) != null; ) {
                s = s.trim();
                if (!s.isEmpty()) out.add(s);
            }
        }
        return out;
    }

    public static List<String> combined(String firstPath, String lastPath) throws IOException {
        List<String> a = loadLines(firstPath);
        List<String> b = loadLines(lastPath);
        ArrayList<String> all = new ArrayList<>(a.size() + b.size());
        all.addAll(a);
        all.addAll(b);
        return all;
    }
}
