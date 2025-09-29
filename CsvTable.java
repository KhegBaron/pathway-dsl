import java.util.*;

public class CsvTable {
    private final List<String> headers;
    private final List<Map<String,String>> rows;

    public CsvTable(List<String> headers, List<Map<String,String>> rows) {
        this.headers = headers;
        this.rows = rows;
    }

    public List<String> getHeaders() { return headers; }
    public List<Map<String,String>> getRows() { return rows; }

    public boolean hasColumn(String name) {
        return headers.contains(name);
    }
}
