package anestesia7;

import java.util.ArrayList;
import java.util.List;

import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;

public class AnestesiaErrorListener extends BaseErrorListener {

    private final List<ErrorDetail> errores = new ArrayList<>();

    @Override
    public void syntaxError(
            Recognizer<?, ?> recognizer,
            Object offendingSymbol,
            int line,
            int charPositionInLine,
            String msg,
            RecognitionException e) {
        String tipo = (recognizer instanceof Lexer) ? "Error Léxico" : "Error Sintáctico";
        errores.add(new ErrorDetail(tipo, line, charPositionInLine, msg));
    }

    public boolean hayErrores() {
        return !errores.isEmpty();
    }

    public List<ErrorDetail> getErrores() {
        return errores;
    }
}