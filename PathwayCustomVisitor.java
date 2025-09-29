import org.antlr.v4.runtime.tree.TerminalNode;
import java.util.*;

// visitor fills IR so runtime can read CSVs + also captures warns/rules
public class PathwayCustomVisitor extends PathwayBaseVisitor<Void> {

    // track what was loaded/defined
    private final Set<String> loaded = new HashSet<>();   // "procedures", "patients"
    private final Set<String> pathways = new HashSet<>();
    private final Set<String> rules = new HashSet<>();

    // check forward refs later
    private final List<Ref> pendingApplyPathways = new ArrayList<>();
    private final List<Ref> pendingAuditPathways = new ArrayList<>();
    private final List<Ref> pendingUseRules = new ArrayList<>();

    // problems
    private final List<String> errors = new ArrayList<>();
    private final List<String> warnings = new ArrayList<>();

    // IR with csv paths, pathways, applied, and warns
    private final PathwayIR ir = new PathwayIR();
    public PathwayIR getIR() { return ir; }

    // location (to attach warns)
    private String currentAuditPathway = null; // set while inside: audit pathway X { ... }
    private String currentRule = null;         // set while inside: rule R { ... }

    //  helper
    private static class Ref {
        String name; int line;
        Ref(String n, int l) { name = n; line = l; }
    }

    // getters
    public boolean hasErrors() { return !errors.isEmpty(); }
    public List<String> getErrors() { return errors; }
    public List<String> getWarnings() { return warnings; }

    // print warnings/errors
    public void report() {
        if (!warnings.isEmpty()) {
            System.out.println("Warnings:");
            for (String w : warnings) System.out.println(w);
        }
        if (!errors.isEmpty()) {
            System.err.println("Semantic errors:");
            for (String e : errors) System.err.println(e);
        }
    }

    // helpers
    private static String stripQuotes(String s) {
        if (s == null) return null;
        if (s.length() >= 2 && s.charAt(0) == '"' && s.charAt(s.length() - 1) == '"') {
            return s.substring(1, s.length() - 1);
        }
        return s;
    }
    private static String loc(int line) { return "Line " + line + ": "; }

    // walk program then check postponed refs
    @Override
    public Void visitProgram(PathwayParser.ProgramContext ctx) {
        super.visitProgram(ctx);

        for (Ref r : pendingApplyPathways) {
            if (!pathways.contains(r.name)) {
                errors.add(loc(r.line) + "unknown pathway '" + r.name + "' in apply.");
            }
        }
        for (Ref r : pendingAuditPathways) {
            if (!pathways.contains(r.name)) {
                errors.add(loc(r.line) + "unknown pathway '" + r.name + "' in audit.");
            }
        }
        for (Ref r : pendingUseRules) {
            if (!rules.contains(r.name)) {
                errors.add(loc(r.line) + "unknown rule '" + r.name + "' used here.");
            }
        }
        return null;
    }

    // load patients/procedures from "file.csv";
    @Override
    public Void visitLoadStatement(PathwayParser.LoadStatementContext ctx) {
        String what = ctx.getChild(1).getText();
        String path = stripQuotes(ctx.STRING().getText());
        loaded.add(what);

        // remember csv path for runtime
        ir.setLoadPath(what, path);

        System.out.println("LOAD " + what.toUpperCase() + " FROM " + path);
        return null;
    }

    // define pathway X { from procedures where COL == "VAL"; }
    @Override
    public Void visitDefineStatement(PathwayParser.DefineStatementContext ctx) {
        TerminalNode nameId = ctx.IDENTIFIER(0);
        TerminalNode colId = ctx.IDENTIFIER(1);
        String value = stripQuotes(ctx.STRING().getText());

        String name = nameId.getText();
        String column = colId.getText();
        int line = ctx.start.getLine();

        if (!loaded.contains("procedures")) {
            errors.add(loc(line) + "define pathway '" + name + "' requires 'procedures' to be loaded first.");
        }
        if (pathways.contains(name)) {
            errors.add(loc(line) + "duplicate pathway name '" + name + "'.");
        } else {
            pathways.add(name);
        }

        // store minimal where-filter in IR
        ir.addPathway(new PathwayIR.PathwayDef(name, column, value));

        System.out.println("DEFINE PATHWAY " + name + " FROM procedures WHERE " + column + " == \"" + value + "\"");
        return super.visitDefineStatement(ctx);
    }

    // apply pathway X to patients;
    @Override
    public Void visitApplyStatement(PathwayParser.ApplyStatementContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        int line = ctx.start.getLine();

        if (!loaded.contains("patients")) {
            errors.add(loc(line) + "apply requires 'patients' to be loaded first.");
        }

        pendingApplyPathways.add(new Ref(name, line));
        ir.addApplied(name); // remember to evaluate this one

        System.out.println("APPLY PATHWAY " + name + " TO patients");
        return null;
    }

    // audit pathway X { ... }
    @Override
    public Void visitAuditStatement(PathwayParser.AuditStatementContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        int line = ctx.start.getLine();

        pendingAuditPathways.add(new Ref(name, line));

        System.out.println("AUDIT PATHWAY " + name + " {");
        String prev = currentAuditPathway;
        currentAuditPathway = name;

        for (PathwayParser.AuditBodyContext body : ctx.auditBody()) {
            visit(body);
        }

        currentAuditPathway = prev;
        System.out.println("}");
        return null;
    }

    // rule R { ... }
    @Override
    public Void visitRuleStatement(PathwayParser.RuleStatementContext ctx) {
        String ruleName = ctx.IDENTIFIER().getText();
        int line = ctx.start.getLine();

        if (rules.contains(ruleName)) {
            errors.add(loc(line) + "duplicate rule name '" + ruleName + "'.");
        } else {
            rules.add(ruleName);
        }

        System.out.println("RULE " + ruleName + " {");

        String prev = currentRule;
        currentRule = ruleName;

        for (PathwayParser.AuditBodyContext body : ctx.auditBody()) {
            visit(body);
        }

        currentRule = prev;
        System.out.println("}");
        return null;
    }

    // check statements (3 forms)
    @Override
    public Void visitCheckStatement(PathwayParser.CheckStatementContext ctx) {
        int line = ctx.start.getLine();

        // check required_stages: all;
        if (ctx.BOOL() == null && ctx.NUMBER() == null) {
            String key = ctx.getChild(1).getText();     // required_stages
            String wordAll = ctx.getChild(3).getText(); // all
            if (!"required_stages".equals(key) || !"all".equals(wordAll)) {
                errors.add(loc(line) + "only 'required_stages: all' is supported in this form.");
            }
            System.out.println("  CHECK required_stages: all");
            return null;
        }

        // check IDENTIFIER : true/false;
        if (ctx.BOOL() != null && ctx.NUMBER() == null) {
            String key = ctx.IDENTIFIER(0).getText();
            String boolVal = ctx.BOOL().getText();
            System.out.println("  CHECK " + key + ": " + boolVal);
            return null;
        }

        // check (max_gap_days|min_gap_days) between A and B: N;
        String which = ctx.getChild(1).getText();
        String left = ctx.IDENTIFIER(0).getText();
        String right = ctx.IDENTIFIER(1).getText();
        int days = Integer.parseInt(ctx.NUMBER().getText());

        if (!"max_gap_days".equals(which) && !"min_gap_days".equals(which)) {
            errors.add(loc(line) + "gap check must be 'max_gap_days' or 'min_gap_days' (got '" + which + "').");
        }
        if (days < 0) {
            errors.add(loc(line) + which + " must be >= 0 (got " + days + ").");
        }
        if (left.equals(right)) {
            errors.add(loc(line) + "gap constraints require two distinct stages (got '" + left + "').");
        }

        System.out.println("  CHECK " + which + " between " + left + " and " + right + ": " + days);
        return null;
    }

    // use rule R1;
    @Override
    public Void visitUseRuleStatement(PathwayParser.UseRuleStatementContext ctx) {
        String ruleName = ctx.IDENTIFIER().getText();
        int line = ctx.start.getLine();

        pendingUseRules.add(new Ref(ruleName, line));
        System.out.println("  USE RULE " + ruleName);


        if (currentAuditPathway != null) {
            ir.applyRuleToPathway(ruleName, currentAuditPathway);
        }
        return null;
    }

    // if IDENT == BOOL then warn "message";
    @Override
    public Void visitConditionalWarn(PathwayParser.ConditionalWarnContext ctx) {
        String field = ctx.IDENTIFIER().getText();
        String boolVal = ctx.BOOL().getText();
        String message = stripQuotes(ctx.STRING().getText());

        System.out.println("  IF " + field + " == " + boolVal + " THEN WARN \"" + message + "\"");

        // attach warn to current rule or current pathway
        PathwayIR.ConditionalWarn w = new PathwayIR.ConditionalWarn(field, "true".equals(boolVal), message);
        if (currentRule != null) {
            ir.addWarnToRule(currentRule, w);
        } else if (currentAuditPathway != null) {
            ir.addWarnToPathway(currentAuditPathway, w);
        }
        return null;
    }
}
