import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.Pattern;

public class CsvLoader {

    private static final Pattern SPLIT_OUTSIDE_QUOTES =
            Pattern.compile(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
    
    public static CsvTable load(String path) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(Paths.get(path), StandardCharsets.UTF_8)) {
            String headerLine = br.readLine();
            if (headerLine == null) throw new IOException("Empty CSV: " + path);

            List<String> headers = parseLine(headerLine);
            List<Map<String,String>> rows = new ArrayList<>();

            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                List<String> cells = parseLine(line);


                if (cells.size() < headers.size()) {
                    while (cells.size() < headers.size()) cells.add("");
                } else if (cells.size() > headers.size()) {
                    cells = cells.subList(0, headers.size());
                }

                Map<String,String> row = new LinkedHashMap<>();
                for (int i = 0; i < headers.size(); i++) {
                    row.put(headers.get(i), unquote(cells.get(i)));
                }
                rows.add(row);
            }
            return new CsvTable(headers, rows);
        }
    }

    private static List<String> parseLine(String line) {
        String[] parts = SPLIT_OUTSIDE_QUOTES.split(line, -1);
        List<String> out = new ArrayList<>(parts.length);
        for (String p : parts) out.add(p);
        return out;
    }

    private static String unquote(String s) {
        if (s != null && s.length() >= 2 && s.startsWith("\"") && s.endsWith("\"")) {
            String t = s.substring(1, s.length() - 1);
            return t.replace("\"", "\"\"");
        }
        return s;
    }
}
