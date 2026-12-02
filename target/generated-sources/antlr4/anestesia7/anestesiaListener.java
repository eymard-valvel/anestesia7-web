// Generated from anestesia7\anestesia.g4 by ANTLR 4.9.2
package anestesia7;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link anestesiaParser}.
 */
public interface anestesiaListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#programa}.
	 * @param ctx the parse tree
	 */
	void enterPrograma(anestesiaParser.ProgramaContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#programa}.
	 * @param ctx the parse tree
	 */
	void exitPrograma(anestesiaParser.ProgramaContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#instruccion}.
	 * @param ctx the parse tree
	 */
	void enterInstruccion(anestesiaParser.InstruccionContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#instruccion}.
	 * @param ctx the parse tree
	 */
	void exitInstruccion(anestesiaParser.InstruccionContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#expresion}.
	 * @param ctx the parse tree
	 */
	void enterExpresion(anestesiaParser.ExpresionContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#expresion}.
	 * @param ctx the parse tree
	 */
	void exitExpresion(anestesiaParser.ExpresionContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#aritmetica}.
	 * @param ctx the parse tree
	 */
	void enterAritmetica(anestesiaParser.AritmeticaContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#aritmetica}.
	 * @param ctx the parse tree
	 */
	void exitAritmetica(anestesiaParser.AritmeticaContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#comparacion}.
	 * @param ctx the parse tree
	 */
	void enterComparacion(anestesiaParser.ComparacionContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#comparacion}.
	 * @param ctx the parse tree
	 */
	void exitComparacion(anestesiaParser.ComparacionContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#asignacion}.
	 * @param ctx the parse tree
	 */
	void enterAsignacion(anestesiaParser.AsignacionContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#asignacion}.
	 * @param ctx the parse tree
	 */
	void exitAsignacion(anestesiaParser.AsignacionContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracion(anestesiaParser.DeclaracionContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#declaracion}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracion(anestesiaParser.DeclaracionContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#tipo_dato}.
	 * @param ctx the parse tree
	 */
	void enterTipo_dato(anestesiaParser.Tipo_datoContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#tipo_dato}.
	 * @param ctx the parse tree
	 */
	void exitTipo_dato(anestesiaParser.Tipo_datoContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#incremento}.
	 * @param ctx the parse tree
	 */
	void enterIncremento(anestesiaParser.IncrementoContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#incremento}.
	 * @param ctx the parse tree
	 */
	void exitIncremento(anestesiaParser.IncrementoContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#impresion}.
	 * @param ctx the parse tree
	 */
	void enterImpresion(anestesiaParser.ImpresionContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#impresion}.
	 * @param ctx the parse tree
	 */
	void exitImpresion(anestesiaParser.ImpresionContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#condicional}.
	 * @param ctx the parse tree
	 */
	void enterCondicional(anestesiaParser.CondicionalContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#condicional}.
	 * @param ctx the parse tree
	 */
	void exitCondicional(anestesiaParser.CondicionalContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#ciclo_for}.
	 * @param ctx the parse tree
	 */
	void enterCiclo_for(anestesiaParser.Ciclo_forContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#ciclo_for}.
	 * @param ctx the parse tree
	 */
	void exitCiclo_for(anestesiaParser.Ciclo_forContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#inicializacion_for}.
	 * @param ctx the parse tree
	 */
	void enterInicializacion_for(anestesiaParser.Inicializacion_forContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#inicializacion_for}.
	 * @param ctx the parse tree
	 */
	void exitInicializacion_for(anestesiaParser.Inicializacion_forContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#condicion_for}.
	 * @param ctx the parse tree
	 */
	void enterCondicion_for(anestesiaParser.Condicion_forContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#condicion_for}.
	 * @param ctx the parse tree
	 */
	void exitCondicion_for(anestesiaParser.Condicion_forContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#incremento_for}.
	 * @param ctx the parse tree
	 */
	void enterIncremento_for(anestesiaParser.Incremento_forContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#incremento_for}.
	 * @param ctx the parse tree
	 */
	void exitIncremento_for(anestesiaParser.Incremento_forContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#declaracion_for}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracion_for(anestesiaParser.Declaracion_forContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#declaracion_for}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracion_for(anestesiaParser.Declaracion_forContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#bloque}.
	 * @param ctx the parse tree
	 */
	void enterBloque(anestesiaParser.BloqueContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#bloque}.
	 * @param ctx the parse tree
	 */
	void exitBloque(anestesiaParser.BloqueContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#termino}.
	 * @param ctx the parse tree
	 */
	void enterTermino(anestesiaParser.TerminoContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#termino}.
	 * @param ctx the parse tree
	 */
	void exitTermino(anestesiaParser.TerminoContext ctx);
	/**
	 * Enter a parse tree produced by {@link anestesiaParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterFactor(anestesiaParser.FactorContext ctx);
	/**
	 * Exit a parse tree produced by {@link anestesiaParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitFactor(anestesiaParser.FactorContext ctx);
}