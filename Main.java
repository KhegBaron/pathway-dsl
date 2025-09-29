import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Usage: java Main <input_file>");
            System.exit(2);
        }

        String filePath = args[0];
        final boolean[] hasError = { false };

        // error listener for syntax errors
        ANTLRErrorListener err = new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer,
                                    Object offendingSymbol,
                                    int line, int charPos,
                                    String msg, RecognitionException e) {
                hasError[0] = true;
                System.err.printf("Line %d:%d - %s%n", line, charPos, msg);
            }
        };

        try {
            // read and lex/parse the DSL file
            CharStream input = CharStreams.fromFileName(filePath);
            PathwayLexer lexer = new PathwayLexer(input);
            lexer.removeErrorListeners();
            lexer.addErrorListener(err);

            CommonTokenStream tokens = new CommonTokenStream(lexer);
            PathwayParser parser = new PathwayParser(tokens);
            parser.removeErrorListeners();
            parser.addErrorListener(err);


            ParseTree tree = parser.program();

            if (hasError[0]) {
                System.err.println("Parsing failed. Errors.");
                System.exit(1);
            }

            // walk the tree with visitor
            PathwayCustomVisitor visitor = new PathwayCustomVisitor();
            visitor.visit(tree);

            // show any semantic warnings/errors
            visitor.report();
            if (visitor.hasErrors()) {
                System.err.println("Semantic analysis failed.");
                System.exit(1);
            }

            System.out.println("Valid DSL input. No syntax or semantic errors found.");

            // grab IR from the visitor; this has csv paths and pathway info
            PathwayIR ir = visitor.getIR();

            // run evaluator to load csv's and print the human-readable report
            Evaluator evaluator = new Evaluator(ir);
            evaluator.runAndPrintHumanReport();

        } catch (IOException e) {
            System.err.println("Error reading file: " + filePath);
            e.printStackTrace();
            System.exit(2);
        }
    }
}
