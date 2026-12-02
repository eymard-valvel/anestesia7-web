package anestesia7;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.RuleNode;
import org.antlr.v4.runtime.tree.TerminalNode;

import anestesia7.anestesiaParser.AritmeticaContext;
import anestesia7.anestesiaParser.AsignacionContext;
import anestesia7.anestesiaParser.BloqueContext;
import anestesia7.anestesiaParser.Ciclo_forContext;
import anestesia7.anestesiaParser.ComparacionContext;
import anestesia7.anestesiaParser.Condicion_forContext;
import anestesia7.anestesiaParser.CondicionalContext;
import anestesia7.anestesiaParser.DeclaracionContext;
import anestesia7.anestesiaParser.Declaracion_forContext;
import anestesia7.anestesiaParser.ExpresionContext;
import anestesia7.anestesiaParser.FactorContext;
import anestesia7.anestesiaParser.ImpresionContext;
import anestesia7.anestesiaParser.IncrementoContext;
import anestesia7.anestesiaParser.Incremento_forContext;
import anestesia7.anestesiaParser.Inicializacion_forContext;
import anestesia7.anestesiaParser.InstruccionContext;
import anestesia7.anestesiaParser.ProgramaContext;
import anestesia7.anestesiaParser.TerminoContext;

public class anestesiaCustomVisitor extends anestesiaBaseVisitor<Object> {

    private final Map<String, Object> variables = new HashMap<>();
    private final Map<String, String> tipos = new HashMap<>();

    private int nivelRecorrido = 0;

    private String obtenerIndentacion() {
        StringBuilder espacios = new StringBuilder();
        for (int i = 0; i < nivelRecorrido; i++) {
            espacios.append("    ");
        }
        return espacios.toString();
    }

    private void imprimirRecorrido(String mensaje) {
        System.out.println(obtenerIndentacion() + "Se encontro: " + mensaje);
    }

    private String obtenerNombreRegla(ParserRuleContext contexto) {
        String nombre = contexto.getClass().getSimpleName();
        nombre = nombre.replace("Context", "");
        nombre = Character.toLowerCase(nombre.charAt(0)) + nombre.substring(1);
        return nombre;
    }

    private String obtenerNombreToken(Token token) {
        String nombre = anestesiaLexer.VOCABULARY.getSymbolicName(token.getType());
        if (nombre == null) {
            nombre = anestesiaLexer.VOCABULARY.getLiteralName(token.getType());
        }
        if (nombre == null) {
            nombre = "TOKEN";
        }
        return nombre;
    }

    /**
     * Recorrido generico: imprime cada regla y cada token con indentacion.
     * Esto es lo que permite ver "se encontro programa, instruccion, ..."
     */
    @Override
    public Object visit(ParseTree tree) {

        if (tree == null) {
            return null;
        }

        if (tree instanceof ParserRuleContext) {

            ParserRuleContext contexto = (ParserRuleContext) tree;
            String nombreRegla = obtenerNombreRegla(contexto);

            imprimirRecorrido(nombreRegla);

            nivelRecorrido++;

            try {
                // Imprime los tokens hijos directos (terminales)
                for (int i = 0; i < tree.getChildCount(); i++) {
                    ParseTree hijo = tree.getChild(i);
                    if (hijo instanceof TerminalNode) {
                        TerminalNode terminal = (TerminalNode) hijo;
                        Token token = terminal.getSymbol();
                        if (token.getType() == Token.EOF) {
                            continue;
                        }
                        imprimirRecorrido(
                                obtenerNombreToken(token) + " -> " + token.getText()
                        );
                    } else if (hijo instanceof ErrorNode) {
                        imprimirRecorrido("ERROR -> " + hijo.getText());
                    }
                }

                return super.visit(tree);

            } finally {
                nivelRecorrido--;
            }
        }

        return super.visit(tree);
    }

    @Override
    public Object visitChildren(RuleNode node) {
        Object resultado = defaultResult();
        for (int i = 0; i < node.getChildCount(); i++) {
            if (!shouldVisitNextChild(node, resultado)) {
                break;
            }
            Object resultadoHijo = visit(node.getChild(i));
            resultado = aggregateResult(resultado, resultadoHijo);
        }
        return resultado;
    }

    // ---------------- Semantica (igual que milenguaje) ----------------

    @Override
    public Object visitPrograma(ProgramaContext ctx) {
        Object result = null;
        for (InstruccionContext instr : ctx.instruccion()) {
            result = visit(instr);
        }
        return result;
    }

    @Override
    public Object visitInstruccion(InstruccionContext ctx) {
        if (ctx.condicional() != null) {
            return visit(ctx.condicional());
        } else if (ctx.expresion() != null) {
            Object resultado = visit(ctx.expresion());
            System.out.println(obtenerIndentacion() + "Resultado de expresion: " + resultado);
            return resultado;
        } else if (ctx.asignacion() != null) {
            return visit(ctx.asignacion());
        } else if (ctx.declaracion() != null) {
            return visit(ctx.declaracion());
        } else if (ctx.incremento() != null) {
            return visit(ctx.incremento());
        } else if (ctx.impresion() != null) {
            return visit(ctx.impresion());
        } else if (ctx.ciclo_for() != null) {
            return visit(ctx.ciclo_for());
        }
        return null;
    }

    @Override
    public Object visitExpresion(ExpresionContext ctx) {
        if (ctx.aritmetica() != null) {
            return visit(ctx.aritmetica());
        } else if (ctx.comparacion() != null) {
            return visit(ctx.comparacion());
        }
        return null;
    }

    @Override
    public Object visitAritmetica(AritmeticaContext ctx) {
        Object result = visit(ctx.termino(0));
        for (int i = 1; i < ctx.termino().size(); i++) {
            String operador = ctx.getChild(i * 2 - 1).getText();
            Object siguiente = visit(ctx.termino(i));
            result = operar(result, siguiente, operador);
        }
        System.out.println(obtenerIndentacion() + "Resultado aritmetico: " + result);
        return result;
    }

    @Override
    public Object visitTermino(TerminoContext ctx) {
        Object result = visit(ctx.factor(0));
        for (int i = 1; i < ctx.factor().size(); i++) {
            String operador = ctx.getChild(i * 2 - 1).getText();
            Object siguiente = visit(ctx.factor(i));
            result = operar(result, siguiente, operador);
        }
        return result;
    }

    @Override
    public Object visitFactor(FactorContext ctx) {
        if (ctx.ENT() != null) {
            return Integer.parseInt(ctx.ENT().getText());
        } else if (ctx.FLOT() != null) {
            return Double.parseDouble(ctx.FLOT().getText());
        } else if (ctx.BOOL() != null) {
            return Boolean.parseBoolean(ctx.BOOL().getText().equals("ON") ? "true" : "false");
        } else if (ctx.STR() != null) {
            String texto = ctx.STR().getText();
            // STR : '//' .*? '\\'  -> quitamos // y \\
            return texto.substring(2, texto.length() - 2);
        } else if (ctx.ID() != null) {
            String nombre = ctx.ID().getText();
            if (!variables.containsKey(nombre)) {
                variables.put(nombre, 0);
            }
            return variables.get(nombre);
        } else if (ctx.expresion() != null) {
            return visit(ctx.expresion());
        }
        return null;
    }

    @Override
    public Object visitComparacion(ComparacionContext ctx) {
        Object exp1 = visit(ctx.aritmetica(0));
        Object exp2 = visit(ctx.aritmetica(1));
        String operador = ctx.getChild(1).getText();

        if (operador.equals("::")) {
            if (exp1 instanceof Number && exp2 instanceof Number) {
                return Double.compare(
                        ((Number) exp1).doubleValue(),
                        ((Number) exp2).doubleValue()
                ) == 0;
            }
            return Objects.equals(exp1, exp2);
        }

        int resultado = comparar(exp1, exp2);

        switch (operador) {
            case ">":
                return resultado > 0;
            case "<":
                return resultado < 0;
            case ">:":
                return resultado >= 0;
            case "<:":
                return resultado <= 0;
            default:
                throw new RuntimeException("Operador no identificado: " + operador);
        }
    }

    @Override
    public Object visitAsignacion(AsignacionContext ctx) {
        String nombre = ctx.ID().getText();
        Object valor = visit(ctx.expresion());
        if (tipos.containsKey(nombre)) {
            valor = convertir(valor, tipos.get(nombre));
        }
        variables.put(nombre, valor);
        System.out.println(obtenerIndentacion() + "Asignacion realizada: " + nombre + " = " + valor);
        return valor;
    }

    @Override
    public Object visitDeclaracion(DeclaracionContext ctx) {
        String nombre = ctx.ID().getText();
        String tipo = ctx.tipo_dato().getText();

        if (variables.containsKey(nombre)) {
            throw new RuntimeException("La variable ya fue declarada: " + nombre);
        }

        Object valor = valorInicial(tipo);
        if (ctx.expresion() != null) {
            valor = convertir(visit(ctx.expresion()), tipo);
        }
        variables.put(nombre, valor);
        tipos.put(nombre, tipo);
        System.out.println(obtenerIndentacion() + "Variable declarada: " + nombre + " = " + valor);
        return valor;
    }

    @Override
    public Object visitDeclaracion_for(Declaracion_forContext ctx) {
        String nombre = ctx.ID().getText();
        String tipo = ctx.tipo_dato().getText();

        if (variables.containsKey(nombre)) {
            throw new RuntimeException("La variable ya fue declarada: " + nombre);
        }

        Object valor = valorInicial(tipo);
        if (ctx.expresion() != null) {
            valor = convertir(visit(ctx.expresion()), tipo);
        }
        variables.put(nombre, valor);
        tipos.put(nombre, tipo);
        System.out.println(obtenerIndentacion() + "Variable declarada en for: " + nombre + " = " + valor);
        return valor;
    }

    @Override
    public Object visitIncremento(IncrementoContext ctx) {
        String nombre = ctx.ID().getText();
        if (!variables.containsKey(nombre)) {
            variables.put(nombre, 0);
        }
        Object valor = variables.get(nombre);
        if (!(valor instanceof Number)) {
            throw new RuntimeException("No se puede incrementar una variable no numerica: " + nombre);
        }
        Number numero = (Number) valor;
        Object nuevoValor;
        if (numero instanceof Double || numero instanceof Float) {
            nuevoValor = numero.doubleValue() + 1;
        } else {
            nuevoValor = numero.intValue() + 1;
        }
        variables.put(nombre, nuevoValor);
        System.out.println(obtenerIndentacion() + "Incremento realizado: " + nombre + " = " + nuevoValor);
        return nuevoValor;
    }

    @Override
    public Object visitImpresion(ImpresionContext ctx) {
        Object resultado = visit(ctx.expresion());
        System.out.println(obtenerIndentacion() + "Salida del programa: " + resultado);
        return resultado;
    }

    @Override
    public Object visitCondicional(CondicionalContext ctx) {
        for (int i = 0; i < ctx.comparacion().size(); i++) {
            Object resultado = visit(ctx.comparacion(i));
            System.out.println(obtenerIndentacion() + "Evaluacion de condicion: " + resultado);
            if (esVerdadero(resultado)) {
                System.out.println(obtenerIndentacion() + "Condicion verdadera: ejecutando bloque");
                return visit(ctx.bloque(i));
            }
        }
        if (ctx.ELSE() != null) {
            System.out.println(obtenerIndentacion() + "Ejecutando bloque ELSE");
            int posicion = ctx.bloque().size() - 1;
            return visit(ctx.bloque(posicion));
        }
        System.out.println(obtenerIndentacion() + "Ninguna condicion se cumplio");
        return null;
    }

    @Override
    public Object visitCiclo_for(Ciclo_forContext ctx) {
        System.out.println(obtenerIndentacion() + "Iniciando ciclo FOR");

        if (ctx.inicializacion_for() != null) {
            visit(ctx.inicializacion_for());
        }

        Object resultado = null;
        int iteraciones = 0;

        while (ctx.condicion_for() == null || esVerdadero(visit(ctx.condicion_for()))) {
            if (iteraciones >= 100000) {
                throw new RuntimeException("Se alcanzo el limite de iteraciones");
            }
            iteraciones++;
            System.out.println(obtenerIndentacion() + "Iteracion FOR numero: " + iteraciones);
            resultado = visit(ctx.bloque());
            if (ctx.incremento_for() != null) {
                visit(ctx.incremento_for());
            }
        }

        System.out.println(
                obtenerIndentacion() + "Finalizacion del ciclo FOR. Total de iteraciones: " + iteraciones
        );
        return resultado;
    }

    @Override
    public Object visitInicializacion_for(Inicializacion_forContext ctx) {
        if (ctx.declaracion_for() != null) {
            return visit(ctx.declaracion_for());
        } else if (ctx.asignacion() != null) {
            return visit(ctx.asignacion());
        }
        return null;
    }

    @Override
    public Object visitCondicion_for(Condicion_forContext ctx) {
        if (ctx.comparacion() != null) {
            return visit(ctx.comparacion());
        }
        return true;
    }

    @Override
    public Object visitIncremento_for(Incremento_forContext ctx) {
        if (ctx.ID() != null) {
            String nombre = ctx.ID().getText();
            if (!variables.containsKey(nombre)) {
                variables.put(nombre, 0);
            }
            Object valor = variables.get(nombre);
            if (!(valor instanceof Number)) {
                throw new RuntimeException("No se puede incrementar una variable no numerica: " + nombre);
            }
            Number numero = (Number) valor;
            Object nuevoValor;
            if (numero instanceof Double || numero instanceof Float) {
                nuevoValor = numero.doubleValue() + 1;
            } else {
                nuevoValor = numero.intValue() + 1;
            }
            variables.put(nombre, nuevoValor);
            System.out.println(obtenerIndentacion() + "Incremento FOR: " + nombre + " = " + nuevoValor);
            return nuevoValor;
        } else if (ctx.asignacion() != null) {
            return visit(ctx.asignacion());
        }
        return null;
    }

    @Override
    public Object visitBloque(BloqueContext ctx) {
        Object resultado = null;
        for (InstruccionContext instr : ctx.instruccion()) {
            resultado = visit(instr);
        }
        return resultado;
    }

    // ---------------- Utilidades ----------------

    private Object operar(Object a, Object b, String operador) {
        if (operador.equals("BLEND") && (a instanceof String || b instanceof String)) {
            return String.valueOf(a) + String.valueOf(b);
        }
        if (!(a instanceof Number) || !(b instanceof Number)) {
            throw new RuntimeException("La operacion " + operador + " requiere valores numericos");
        }
        Number n1 = (Number) a;
        Number n2 = (Number) b;
        boolean decimal = n1 instanceof Double || n1 instanceof Float
                || n2 instanceof Double || n2 instanceof Float;

        if (decimal) {
            double x = n1.doubleValue();
            double y = n2.doubleValue();
            switch (operador) {
                case "BLEND": return x + y;
                case "SUBTRACT": return x - y;
                case "STACK": return x * y;
                case "SPLIT":
                    if (y == 0) throw new RuntimeException("No se puede dividir entre cero");
                    return x / y;
            }
        } else {
            int x = n1.intValue();
            int y = n2.intValue();
            switch (operador) {
                case "BLEND": return x + y;
                case "SUBTRACT": return x - y;
                case "STACK": return x * y;
                case "SPLIT":
                    if (y == 0) throw new RuntimeException("No se puede dividir entre cero");
                    return x / y;
            }
        }
        throw new RuntimeException("Operacion no reconocida: " + operador);
    }

    private int comparar(Object a, Object b) {
        if (a instanceof Number && b instanceof Number) {
            return Double.compare(((Number) a).doubleValue(), ((Number) b).doubleValue());
        }
        if (a instanceof String && b instanceof String) {
            return ((String) a).compareTo((String) b);
        }
        if (a instanceof Boolean && b instanceof Boolean) {
            return Boolean.compare((Boolean) a, (Boolean) b);
        }
        throw new RuntimeException("No se pueden comparar estos tipos de datos");
    }

    private boolean esVerdadero(Object valor) {
        if (valor instanceof Boolean) return (Boolean) valor;
        if (valor instanceof Number) return ((Number) valor).doubleValue() != 0;
        if (valor instanceof String) return !((String) valor).isEmpty();
        return false;
    }

    private Object valorInicial(String tipo) {
        switch (tipo) {
            case "BEAT": return 0;
            case "TONE": return 0.0;
            case "TRACK": return false;
            case "LYRICS": return "";
            default:
                throw new RuntimeException("Tipo de dato no reconocido: " + tipo);
        }
    }

    private Object convertir(Object valor, String tipo) {
        switch (tipo) {
            case "BEAT":
                if (valor instanceof Number) return ((Number) valor).intValue();
                throw new RuntimeException("No se puede convertir el valor a BEAT");
            case "TONE":
                if (valor instanceof Number) return ((Number) valor).doubleValue();
                throw new RuntimeException("No se puede convertir el valor a TONE");
            case "TRACK":
                if (valor instanceof Boolean) return valor;
                if (valor instanceof Number) return ((Number) valor).doubleValue() != 0;
                throw new RuntimeException("No se puede convertir el valor a TRACK");
            case "LYRICS":
                return String.valueOf(valor);
            default:
                throw new RuntimeException("Tipo de dato no reconocido: " + tipo);
        }
    }
}