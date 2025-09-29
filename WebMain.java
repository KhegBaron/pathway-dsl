import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class WebMain {

    private static final int PORT = 8080;

    public static void main(String[] args) throws Exception {
        HttpServer http = HttpServer.create(new InetSocketAddress(PORT), 0);
        http.createContext("/", WebMain::root);
        http.createContext("/run", WebMain::run);
        http.setExecutor(null);
        System.out.println("Local UI on http://localhost:" + PORT);
        http.start();
    }

    // GET /
    private static void root(HttpExchange req) throws IOException {
        if (!"GET".equalsIgnoreCase(req.getRequestMethod())) {
            reply(req, 405, "text/plain", "Method Not Allowed");
            return;
        }

        String html =
                "<!doctype html><html lang='en'><head><meta charset='utf-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>Pathway DSL — Health Audit</title>" +
                        "<style>" +
                        ":root{" +
                        "  --bg:#f4fbf9;--card:#ffffff;--ink:#0b2e2a;--muted:#5b7a76;" +
                        "  --brand:#0ca678;--brand-2:#12b886;--accent:#e6fcf5;--shadow:0 6px 24px rgba(0,0,0,.06);" +
                        "}" +
                        "html,body{height:100%;}" +
                        "body{margin:0;background:linear-gradient(180deg,#f7fffb, #f0fbf7 35%, #eef9f5);" +
                        "  font:15px/1.5 system-ui, -apple-system, Segoe UI, Roboto, Arial; color:var(--ink);}" +
                        ".wrap{max-width:980px;margin:40px auto;padding:0 20px;}" +
                        ".brand{display:flex;align-items:center;gap:12px;margin-bottom:20px}" +
                        ".logo{width:44px;height:44px;border-radius:10px;background:radial-gradient(circle at 30% 30%,#b2f2e8, #0ca678);" +
                        "  box-shadow:var(--shadow);position:relative;}" +
                        ".logo:after{content:'';position:absolute;inset:10px;border-radius:6px;background:#fff3;}" +
                        ".title{font-size:22px;font-weight:700;letter-spacing:.2px}" +
                        ".subtitle{color:var(--muted);margin-top:-6px}" +
                        ".grid{display:grid;grid-template-columns:1fr;gap:18px}" +
                        "@media(min-width:900px){.grid{grid-template-columns:1.1fr .9fr}}" +
                        ".card{background:var(--card);border-radius:14px;box-shadow:var(--shadow);padding:18px}" +
                        ".card h3{margin:0 0 10px 0;font-size:16px}" +
                        "textarea{width:100%;min-height:280px;border:1px solid #d8efe8;border-radius:10px;padding:12px 12px;" +
                        "  font-family:ui-monospace, SFMono-Regular, Menlo, Consolas, monospace; font-size:13px;resize:vertical;background:#fbfffe}" +
                        ".controls{display:flex;gap:10px;flex-wrap:wrap;margin-top:10px}" +
                        ".btn{appearance:none;border:0;border-radius:10px;padding:10px 14px;font-weight:600;cursor:pointer;" +
                        "  background:var(--brand);color:white;box-shadow:var(--shadow);}" +
                        ".btn.secondary{background:#e9faf5;color:#0b2e2a;border:1px solid #c8efe4}" +
                        ".note{font-size:13px;color:var(--muted);margin-top:8px}" +
                        ".report pre{white-space:pre-wrap;background:#0f1514;color:#ebfffb;border-radius:12px;padding:14px;max-height:70vh;overflow:auto}" +
                        ".pill{display:inline-flex;align-items:center;gap:8px;background:var(--accent);padding:8px 12px;border-radius:999px;" +
                        "  border:1px solid #b6f3e2;font-size:13px;color:#085c4b}" +
                        ".list{margin:10px 0 0 0;padding:0;list-style:none}" +
                        ".list li{display:flex;align-items:flex-start;gap:10px;padding:10px 0;border-bottom:1px solid #eef7f3}" +
                        ".badge{font-size:11px;font-weight:700;color:#0b2e2a;background:#d3f9d8;border:1px solid #b2f2b2;border-radius:999px;padding:2px 8px}" +
                        ".kbd{font-family:ui-monospace,monospace;background:#f1f5f4;border:1px solid #dfe8e6;border-bottom-width:2px;border-radius:6px;padding:1px 6px}" +
                        "</style>" +
                        "</head><body>" +
                        "<div class='wrap'>" +
                        "<div class='brand'>" +
                        "<div class='logo'></div>" +
                        "<div><div class='title'>Pathway DSL — Health Audit</div>" +
                        "<div class='subtitle'>Load patient + procedure CSVs, define a pathway, and audit timelines</div></div>" +
                        "</div>" +
                        "<div class='grid'>" +
                        "<div class='card'>" +
                        "<h3> Code Editor</h3>" +
                        "<form method='POST' action='/run'>" +
                        "<textarea id='dsl' name='dsl' placeholder=' source code here ....'></textarea>" +
                        "<div class='controls'>" +
                        "<button class='btn' type='submit'>Run Audit</button>" +
                        "<button class='btn secondary' type='button' id='sampleBtn'>Load Sample Source Code</button>" +
                        "<button class='btn secondary' type='button' id='clearBtn'>Clear</button>" +
                        "</div>" +
                        "<div class='note'>CSV paths come from the current folder.</div>" +
                        "</form>" +
                        "</div>" +
                        "<div class='card'>" +
                        "<h3>Process</h3>" +
                        "<ul class='list'>" +
                        "<li><span class='badge'>1</span><div><b>Load Data</b><br><code>load patients from \"patient_recovery.csv\";</code><br><code>load procedures from \"procedures.csv\";</code></div></li>" +
                        "<li><span class='badge'>2</span><div><b>Define Pathway</b><br><code>define pathway KneeRecovery { from procedures where procedure_id == \"PROC01\"; }</code></div></li>" +
                        "<li><span class='badge'>3</span><div><b>Apply & Audit</b><br><code>apply pathway KneeRecovery to patients;</code><br><code>audit pathway KneeRecovery { check required_stages: all; }</code></div></li>" +
                        "<li><span class='badge'>4</span><div><b>Use a Rule</b><br><code>rule CriticalRule { if rehab == false then warn \"Rehab stage missing!\"; }</code><br>" +
                        "<code>audit pathway AppendectomyPath { use rule CriticalRule; }</code></div></li>" +
                        "</ul>" +
                        "</div>" +
                        "</div>" +
                        "<div style='text-align:center;margin-top:22px;color:var(--muted);font-size:13px'>Clinical pathway Demo </div>" +
                        "</div>" +
                        "<script>" +
                        "const sample = " +
                        "  'load patients from \"patient_recovery.csv\";\\n' +" +
                        "  'load procedures from \"procedures.csv\";\\n\\n' +" +
                        "  'define pathway KneeRecovery {\\n' +" +
                        "  '  from procedures where procedure_id == \"PROC01\";\\n' +" +
                        "  '}\\n\\n' +" +
                        "  'apply pathway KneeRecovery to patients;\\n\\n' +" +
                        "  'audit pathway KneeRecovery {\\n' +" +
                        "  '  check required_stages: all;\\n' +" +
                        "  '}\\n';" +
                        "document.getElementById('sampleBtn').addEventListener('click', ()=>{" +
                        "  document.getElementById('dsl').value = sample;" +
                        "});" +
                        "document.getElementById('clearBtn').addEventListener('click', ()=>{" +
                        "  document.getElementById('dsl').value='';" +
                        "  document.getElementById('dsl').focus();" +
                        "});" +
                        "</script>" +
                        "</body></html>";

        reply(req, 200, "text/html; charset=utf-8", html);
    }

    // POST /run
    private static void run(HttpExchange req) throws IOException {
        if (!"POST".equalsIgnoreCase(req.getRequestMethod())) {
            reply(req, 405, "text/plain", "Method Not Allowed");
            return;
        }

        String body = new String(req.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        String dsl = formValue(body, "dsl");

        if (dsl == null || dsl.trim().isEmpty()) {
            reply(req, 400, "text/plain; charset=utf-8", "No DSL provided.");
            return;
        }

        String report;
        try {
            report = evalDsl(dsl);
        } catch (Exception e) {
            StringWriter sw = new StringWriter();
            e.printStackTrace(new PrintWriter(sw));
            report = "ERROR:\\n" + sw;
        }

        String html =
                "<!doctype html><html lang='en'><head><meta charset='utf-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>Audit Report — Pathway DSL</title>" +
                        "<style>" +
                        "body{margin:0;background:#f4fbf9;font:15px/1.5 system-ui,-apple-system,Segoe UI,Roboto,Arial;color:#0b2e2a}" +
                        ".wrap{max-width:980px;margin:34px auto;padding:0 20px}" +
                        ".card{background:#fff;border-radius:14px;box-shadow:0 6px 24px rgba(0,0,0,.06);padding:18px}" +
                        ".top{display:flex;align-items:center;justify-content:space-between;gap:10px;margin-bottom:14px}" +
                        ".btn{appearance:none;border:0;border-radius:10px;padding:10px 14px;font-weight:600;cursor:pointer;background:#0ca678;color:white}" +
                        ".report pre{white-space:pre-wrap;background:#0f1514;color:#ebfffb;border-radius:12px;padding:14px;max-height:70vh;overflow:auto}" +
                        "</style></head><body>" +
                        "<div class='wrap'>" +
                        "<div class='card'>" +
                        "<div class='top'>" +
                        "<div><b>Audit Report</b><div style='color:#5b7a76;font-size:13px'>Complete</div></div>" +
                        "<a class='btn' href='/'>&larr; Back</a>" +
                        "</div>" +
                        "<div class='report'><pre>" + escape(report) + "</pre></div>" +
                        "</div>" +
                        "</div>" +
                        "</body></html>";

        reply(req, 200, "text/html; charset=utf-8", html);
    }

    // runs lexer+parser+visitor and captures stdout
    private static String evalDsl(String dslText) throws Exception {
        final boolean[] syntaxBad = { false };

        ANTLRErrorListener err = new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> r, Object sym, int line, int col, String msg, RecognitionException e) {
                syntaxBad[0] = true;
            }
        };

        CharStream input = CharStreams.fromString(dslText);
        PathwayLexer lexer = new PathwayLexer(input);
        lexer.removeErrorListeners();
        lexer.addErrorListener(err);

        CommonTokenStream tokens = new CommonTokenStream(lexer);
        PathwayParser parser = new PathwayParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(err);

        ParseTree tree = parser.program();
        if (syntaxBad[0]) {
            return "Parsing failed. Syntax errors found.";
        }

        PathwayCustomVisitor visitor = new PathwayCustomVisitor();
        visitor.visit(tree);
        visitor.report();

        if (visitor.hasErrors()) {
            return "Semantic analysis failed.\\n" + String.join("\\n", visitor.getErrors());
        }

        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        PrintStream prevOut = System.out;
        try (PrintStream ps = new PrintStream(buf, true, StandardCharsets.UTF_8)) {
            System.setOut(ps);
            PathwayIR ir = visitor.getIR();
            Evaluator ev = new Evaluator(ir);
            ev.runAndPrintHumanReport();
        } finally {
            System.setOut(prevOut);
        }

        return buf.toString(StandardCharsets.UTF_8);
    }

    // small helpers
    private static void reply(HttpExchange req, int code, String ct, String body) throws IOException {
        Headers h = req.getResponseHeaders();
        h.set("Content-Type", ct);
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        req.sendResponseHeaders(code, bytes.length);
        try (OutputStream os = req.getResponseBody()) {
            os.write(bytes);
        }
    }

    private static String formValue(String body, String name) {
        // very small x-www-form-urlencoded parser
        try {
            String[] parts = body.split("&");
            for (String p : parts) {
                int eq = p.indexOf('=');
                if (eq < 0) continue;
                String k = URLDecoder.decode(p.substring(0, eq), "UTF-8");
                if (!name.equals(k)) continue;
                return URLDecoder.decode(p.substring(eq + 1), "UTF-8");
            }
        } catch (Exception ignored) {}
        return null;
    }

    private static String escape(String s) {
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
    }
}
