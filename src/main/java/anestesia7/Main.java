package anestesia7;

import java.io.IOException;

import org.antlr.v4.gui.Trees;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;


public class Main {

    private static final String EXTENSION = "ANS";
    private static final String DIRBASE = "src/test/resources/";

    public static void main(String[] args) throws IOException {

        String[] files = args.length == 0
                ? new String[]{"test." + EXTENSION}
                : args;

        System.out.println("Dirbase: " + DIRBASE);

        for (String file : files) {

            System.out.println("START: " + file);

            CharStream in = CharStreams.fromFileName(DIRBASE + file);

            anestesiaLexer lexer = new anestesiaLexer(in);

            ErrorListener errores = new ErrorListener();

            lexer.removeErrorListeners();
            lexer.addErrorListener(errores);

            CommonTokenStream tokens = new CommonTokenStream(lexer);

            tokens.fill();

            System.out.println("TOKENS: ");
            tokens.getTokens().forEach(token -> {
                System.out.println(
                        "Texto: " + token.getText()
                        + "| Tipo: " + anestesiaLexer.VOCABULARY.getSymbolicName(token.getType())
                        + "| Ln: " + token.getLine()
                        + " , Col: " + token.getCharPositionInLine()
                );
            });

            anestesiaParser parser = new anestesiaParser(tokens);

            parser.removeErrorListeners();
            parser.addErrorListener(errores);

            anestesiaParser.ProgramaContext tree = parser.programa();

            if (errores.hayErrores()) {
                System.out.println("El programa contiene errores. No se ejecutara.");
                continue;
            }

            System.out.println("\nRESULTADOS: ");

            anestesiaCustomVisitor visitor = new anestesiaCustomVisitor();
            visitor.visit(tree);

            System.out.println("FINISH: " + file);

            // Muestra el arbol grafico (ventana Swing)
            Trees.inspect(tree, parser);
        }
    }

    private static class ErrorListener extends BaseErrorListener {

        private boolean errores = false;

        @Override
        public void syntaxError(
                Recognizer<?, ?> recognizer,
                Object offendingSymbol,
                int line,
                int charPositionInLine,
                String msg,
                RecognitionException e) {

            errores = true;

            System.out.println(
                    "Error en linea " + line
                    + ", columna " + charPositionInLine
                    + ": " + msg
            );
        }

        public boolean hayErrores() {
            return errores;
        }
    }
}