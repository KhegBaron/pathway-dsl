import java.util.*;

public class PathwayIR {

    // table name -> csv path (e.g., "patients" -> "patient_recovery.csv")
    private final Map<String, String> loadPaths = new HashMap<>();

    // pathway name -> def (what to filter on in procedures.csv)
    private final Map<String, PathwayDef> pathways = new HashMap<>();

    // which pathways were applied
    private final List<String> applied = new ArrayList<>();

    // warnings: collected on pathways and rules
    private final Map<String, List<ConditionalWarn>> pathwayWarns = new HashMap<>();
    private final Map<String, List<ConditionalWarn>> ruleWarns = new HashMap<>();

    //  load paths
    public void setLoadPath(String tableName, String path) { loadPaths.put(tableName, path); }
    public String getLoadPath(String tableName) { return loadPaths.get(tableName); }
    public Map<String, String> getAllLoadPaths() { return Collections.unmodifiableMap(loadPaths); }

    //  pathways
    public void addPathway(PathwayDef def) { pathways.put(def.name, def); }
    public PathwayDef getPathway(String name) { return pathways.get(name); }
    public Map<String, PathwayDef> getAllPathways() { return Collections.unmodifiableMap(pathways); }

    // applied
    public void addApplied(String name) { applied.add(name); }
    public List<String> getApplied() { return Collections.unmodifiableList(applied); }

    // warns: attach directly to a pathway
    public void addWarnToPathway(String pathwayName, ConditionalWarn w) {
        pathwayWarns.computeIfAbsent(pathwayName, k -> new ArrayList<>()).add(w);
    }

    //  warns: define inside a rule
    public void addWarnToRule(String ruleName, ConditionalWarn w) {
        ruleWarns.computeIfAbsent(ruleName, k -> new ArrayList<>()).add(w);
    }

    //  apply rule warns to a pathway
    public void applyRuleToPathway(String ruleName, String pathwayName) {
        List<ConditionalWarn> list = ruleWarns.get(ruleName);
        if (list == null || list.isEmpty()) return;
        pathwayWarns.computeIfAbsent(pathwayName, k -> new ArrayList<>()).addAll(list);
    }

    //  get warns for a pathway
    public List<ConditionalWarn> getWarnsForPathway(String pathwayName) {
        return pathwayWarns.getOrDefault(pathwayName, Collections.emptyList());
    }

    // minimal description of: define pathway X { from procedures where col == "val"; }
    public static class PathwayDef {
        public final String name;
        public final String table;   // "procedures"
        public final String column;  // e.g. procedure_id
        public final String value;   // e.g. "PROC01"

        public PathwayDef(String name, String column, String value) {
            this.name = name;
            this.table = "procedures";
            this.column = column;
            this.value = value;
        }

        @Override
        public String toString() {
            return "PathwayDef{name='" + name + "', table='" + table +
                    "', column='" + column + "', value=\"" + value + "\"}";
        }
    }

    // simple model of: if IDENT == BOOL then warn "msg"
    public static class ConditionalWarn {
        public final String field;      // e.g. rehab
        public final boolean equalsVal; // true or false
        public final String message;    // warn text

        public ConditionalWarn(String field, boolean equalsVal, String message) {
            this.field = field;
            this.equalsVal = equalsVal;
            this.message = message;
        }
    }
}
