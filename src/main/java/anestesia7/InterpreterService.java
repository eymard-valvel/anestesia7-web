package anestesia7;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.springframework.stereotype.Service;

@Service
public class InterpreterService {

    private static final Pattern SEMANTIC_ERROR_PATTERN =
            Pattern.compile("\\[ERROR SEMANTICO\\] Linea (\\d+), Columna (\\d+):\\s*([\\s\\S]*?)(?=\\n\\[ERROR SEMANTICO\\]|$)");

    public synchronized ExecutionResponse ejecutar(String codigoFuente) {
        List<ErrorDetail> errores = new ArrayList<>();
        ByteArrayOutputStream bufferOut = new ByteArrayOutputStream();
        ByteArrayOutputStream bufferErr = new ByteArrayOutputStream();
        PrintStream salidaOriginal = System.out;
        PrintStream errorOriginal = System.err;

        try {
            CharStream in = CharStreams.fromString(codigoFuente);
            anestesiaLexer lexer = new anestesiaLexer(in);
            AnestesiaErrorListener listener = new AnestesiaErrorListener();

            lexer.removeErrorListeners();
            lexer.addErrorListener(listener);

            CommonTokenStream tokens = new CommonTokenStream(lexer);
            anestesiaParser parser = new anestesiaParser(tokens);

            parser.removeErrorListeners();
            parser.addErrorListener(listener);

            anestesiaParser.ProgramaContext tree = parser.programa();
            TreeNode arbolVisual = construirArbol(tree);

            if (listener.hayErrores()) {
                return new ExecutionResponse(false, "", "", listener.getErrores(), arbolVisual);
            }

            System.setOut(new PrintStream(bufferOut, true, StandardCharsets.UTF_8));
            System.setErr(new PrintStream(bufferErr, true, StandardCharsets.UTF_8));

            anestesiaCustomVisitor visitor = new anestesiaCustomVisitor();
            visitor.visit(tree);

            String trazaCompleta = bufferOut.toString(StandardCharsets.UTF_8);
            String salidaLimpia = extraerSalidasPrograma(trazaCompleta);
            String textoErrores = bufferErr.toString(StandardCharsets.UTF_8);

            if (!textoErrores.isBlank()) {
                errores.addAll(parsearErroresSemanticos(textoErrores));
            }

            boolean exito = errores.isEmpty();
            return new ExecutionResponse(exito, salidaLimpia, trazaCompleta, errores, arbolVisual);
        } catch (RuntimeException ex) {
            errores.add(new ErrorDetail("Error de Ejecución", 1, 0, ex.getMessage()));
            String trazaParcial = bufferOut.toString(StandardCharsets.UTF_8);
            String salidaParcial = extraerSalidasPrograma(trazaParcial);
            return new ExecutionResponse(false, salidaParcial, trazaParcial, errores, null);
        } catch (Exception ex) {
            errores.add(new ErrorDetail("Error Interno", 1, 0, ex.getMessage()));
            return new ExecutionResponse(false, "", "", errores, null);
        } finally {
            System.setOut(salidaOriginal);
            System.setErr(errorOriginal);
        }
    }

    private TreeNode construirArbol(ParseTree node) {
        if (node == null) {
            return null;
        }
        if (node instanceof ParserRuleContext ctx) {
            String nombreRegla = anestesiaParser.ruleNames[ctx.getRuleIndex()];
            Token inicio = ctx.getStart();
            int linea = inicio != null ? inicio.getLine() : 0;
            int columna = inicio != null ? inicio.getCharPositionInLine() : 0;
            List<TreeNode> hijos = new ArrayList<>();
            for (int i = 0; i < ctx.getChildCount(); i++) {
                TreeNode hijo = construirArbol(ctx.getChild(i));
                if (hijo != null) {
                    hijos.add(hijo);
                }
            }
            return new TreeNode(nombreRegla, "rule", linea, columna, hijos);
        }
        if (node instanceof ErrorNode errorNode) {
            Token simbolo = errorNode.getSymbol();
            int linea = simbolo != null ? simbolo.getLine() : 0;
            int columna = simbolo != null ? simbolo.getCharPositionInLine() : 0;
            return new TreeNode("ERROR: " + errorNode.getText(), "error", linea, columna, List.of());
        }
        if (node instanceof TerminalNode terminal) {
            Token simbolo = terminal.getSymbol();
            if (simbolo.getType() == Token.EOF) {
                return null;
            }
            String nombreToken = anestesiaLexer.VOCABULARY.getSymbolicName(simbolo.getType());
            if (nombreToken == null) {
                nombreToken = anestesiaLexer.VOCABULARY.getLiteralName(simbolo.getType());
            }
            if (nombreToken == null) {
                nombreToken = "TOKEN";
            }
            String etiqueta = nombreToken + " → " + simbolo.getText();
            return new TreeNode(etiqueta, "token", simbolo.getLine(), simbolo.getCharPositionInLine(), List.of());
        }
        return null;
    }

    private List<ErrorDetail> parsearErroresSemanticos(String textoErrores) {
        List<ErrorDetail> lista = new ArrayList<>();
        Matcher matcher = SEMANTIC_ERROR_PATTERN.matcher(textoErrores);
        while (matcher.find()) {
            int linea = Integer.parseInt(matcher.group(1));
            int columna = Integer.parseInt(matcher.group(2));
            String mensaje = matcher.group(3).trim();
            lista.add(new ErrorDetail("Error Semántico", linea, columna, mensaje));
        }
        if (lista.isEmpty()) {
            lista.add(new ErrorDetail("Error Semántico", 1, 0, textoErrores.trim()));
        }
        return lista;
    }

    private String extraerSalidasPrograma(String trazaCompleta) {
        StringBuilder salidas = new StringBuilder();
        String[] lineas = trazaCompleta.split("\\R");
        for (String linea : lineas) {
            String recortada = linea.trim();
            if (recortada.startsWith("Salida del programa: ")) {
                if (salidas.length() > 0) {
                    salidas.append("\n");
                }
                salidas.append(recortada.substring("Salida del programa: ".length()));
            }
        }
        return salidas.toString();
    }
}