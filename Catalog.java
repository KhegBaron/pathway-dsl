import java.io.IOException;
import java.util.*;

public class Catalog {
    private final Map<String, CsvTable> tables = new HashMap<>();

    public void loadTable(String logicalName, String filePath) throws IOException {
        CsvTable t = CsvLoader.load(filePath);
        tables.put(logicalName, t);
    }

    public CsvTable get(String logicalName) {
        CsvTable t = tables.get(logicalName);
        if (t == null) throw new IllegalStateException("Table not loaded: " + logicalName);
        return t;
    }

    public boolean isLoaded(String logicalName) {
        return tables.containsKey(logicalName);
    }
}
