import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

public class Evaluator {

    private final PathwayIR ir;
    private final Catalog catalog;

    public Evaluator(PathwayIR ir) {
        this.ir = ir;
        this.catalog = new Catalog();
    }

    // entry point: load data and print reports for each applied pathway
    public void runAndPrintHumanReport() {
        try {
            ensureLoaded("patients");
            ensureLoaded("procedures");
        } catch (IOException e) {
            throw new RuntimeException("Failed to load csv: " + e.getMessage(), e);
        }

        CsvTable patients = catalog.get("patients");
        CsvTable procedures = catalog.get("procedures");

        // run each applied pathway in order
        for (String pName : ir.getApplied()) {
            PathwayIR.PathwayDef def = ir.getPathway(pName);

            System.out.println("Output of Pathway Audit: [" + pName + "]");
            if (def == null) {
                System.out.println("(no definition found)");
                System.out.println();
                continue;
            }

            List<Transition> plan = pickTransitions(procedures, def.column, def.value);
            if (plan.isEmpty()) {
                System.out.println("(no transitions found for " + def.column + " == \"" + def.value + "\")");
                System.out.println();
                continue;
            }

            // required stages are union of from/to in order seen
            List<String> stageOrder = computeStageOrder(plan);

            // for each patient row with this procedure_id, evaluate
            for (Map<String,String> row : patients.getRows()) {
                String procId = row.getOrDefault("procedure_id", "");
                if (!Objects.equals(procId, def.value)) continue;

                String pid = row.getOrDefault("patient_id", "(unknown)");

                // collect missing + present
                List<String> missing = new ArrayList<>();
                Map<String, LocalDate> stageDates = new HashMap<>();
                for (String st : stageOrder) {
                    LocalDate d;
                    try { d = DateUtil.parseDate(row.getOrDefault(st, "")); }
                    catch (Exception ex) { d = null; }
                    if (d == null) missing.add(st);
                    else stageDates.put(st, d);
                }

                // print per-patient section
                System.out.println();
                System.out.println("Patient " + pid + ":");

                // fire warns based on presence/absence BEFORE the rest
                List<PathwayIR.ConditionalWarn> warns = ir.getWarnsForPathway(pName);
                if (!warns.isEmpty()) {
                    for (PathwayIR.ConditionalWarn w : warns) {
                        boolean isPresent = stageDates.containsKey(w.field);
                        boolean isMissing = missing.contains(w.field);

                        if (w.equalsVal && isPresent) {
                            System.out.println("  - Warning: " + w.message);
                        }
                        if (!w.equalsVal && isMissing) {
                            System.out.println("  - Warning: " + w.message);
                        }
                    }
                }

                // if anything is missing, list them and move on
                if (!missing.isEmpty()) {
                    for (String m : missing) {
                        System.out.println("  - Missing stage: " + m);
                    }
                    continue;
                }

                // check monotonic order along stageOrder
                boolean orderOk = true;
                for (int i = 1; i < stageOrder.size(); i++) {
                    LocalDate a = stageDates.get(stageOrder.get(i - 1));
                    LocalDate b = stageDates.get(stageOrder.get(i));
                    if (a != null && b != null && b.isBefore(a)) {
                        orderOk = false;
                        break;
                    }
                }

                // check max gaps and print delays
                List<String> delays = new ArrayList<>();
                for (Transition t : plan) {
                    LocalDate a = stageDates.get(t.from);
                    LocalDate b = stageDates.get(t.to);
                    if (a == null || b == null) continue;
                    long days = DateUtil.daysBetween(a, b);
                    if (days > t.maxGapDays) {
                        delays.add("  - Delay: " + t.to + " occurred " + days + " days after " + t.from +
                                " (expected \u2264 " + t.maxGapDays + ")");
                    }
                }

                // print messages to match your example style
                if (delays.isEmpty()) {
                    System.out.println("  - All required stages present");
                    System.out.println(orderOk ? "  - Stage order correct" : "  - Stage order incorrect");
                    System.out.println("  - All stage gaps within allowed limits");
                } else {
                    for (String d : delays) System.out.println(d);
                }
            }
            System.out.println();
        }
    }

    private void ensureLoaded(String tableName) throws IOException {
        if (!catalog.isLoaded(tableName)) {
            String path = ir.getLoadPath(tableName);
            if (path == null) throw new IOException("No path for table: " + tableName);
            catalog.loadTable(tableName, path);
        }
    }

    // read transitions that match the define filter (e.g., procedure_id == "PROC01")
    private List<Transition> pickTransitions(CsvTable proc, String col, String val) {
        List<Transition> list = new ArrayList<>();
        for (Map<String,String> r : proc.getRows()) {
            String cell = r.getOrDefault(col, "");
            if (!Objects.equals(cell, val)) continue;

            String from = r.getOrDefault("from_stage", "").trim();
            String to   = r.getOrDefault("to_stage", "").trim();
            int gap = parseIntSafe(r.getOrDefault("max_gap_days", "0"), 0);

            if (!from.isEmpty() && !to.isEmpty()) {
                list.add(new Transition(from, to, gap));
            }
        }
        return list;
    }

    private List<String> computeStageOrder(List<Transition> plan) {
        // keep first from, then each to, preserving order, no duplicates
        LinkedHashSet<String> set = new LinkedHashSet<>();
        for (Transition t : plan) {
            set.add(t.from);
            set.add(t.to);
        }
        return new ArrayList<>(set);
    }

    private int parseIntSafe(String s, int dflt) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return dflt; }
    }

    private static class Transition {
        String from;
        String to;
        int maxGapDays;
        Transition(String f, String t, int g) { from = f; to = t; maxGapDays = g; }
    }
}
