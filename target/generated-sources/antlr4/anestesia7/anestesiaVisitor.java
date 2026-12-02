// Generated from anestesia7\anestesia.g4 by ANTLR 4.9.2
package anestesia7;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link anestesiaParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface anestesiaVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(anestesiaParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#instruccion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruccion(anestesiaParser.InstruccionContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#expresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpresion(anestesiaParser.ExpresionContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#aritmetica}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAritmetica(anestesiaParser.AritmeticaContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#comparacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparacion(anestesiaParser.ComparacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#asignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignacion(anestesiaParser.AsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#declaracion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracion(anestesiaParser.DeclaracionContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#tipo_dato}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipo_dato(anestesiaParser.Tipo_datoContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#incremento}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIncremento(anestesiaParser.IncrementoContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#impresion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImpresion(anestesiaParser.ImpresionContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#condicional}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicional(anestesiaParser.CondicionalContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#ciclo_for}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCiclo_for(anestesiaParser.Ciclo_forContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#inicializacion_for}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInicializacion_for(anestesiaParser.Inicializacion_forContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#condicion_for}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicion_for(anestesiaParser.Condicion_forContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#incremento_for}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIncremento_for(anestesiaParser.Incremento_forContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#declaracion_for}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaracion_for(anestesiaParser.Declaracion_forContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#bloque}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBloque(anestesiaParser.BloqueContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#termino}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTermino(anestesiaParser.TerminoContext ctx);
	/**
	 * Visit a parse tree produced by {@link anestesiaParser#factor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFactor(anestesiaParser.FactorContext ctx);
}