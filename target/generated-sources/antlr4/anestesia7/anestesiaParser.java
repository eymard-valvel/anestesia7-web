// Generated from anestesia7\anestesia.g4 by ANTLR 4.9.2
package anestesia7;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class anestesiaParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.9.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		IF=1, ELSE_IF=2, ELSE=3, FOR=4, PRINT=5, SCANNER=6, T_ENT=7, T_FLOT=8, 
		T_BOOL=9, T_STR=10, BOOL=11, OP_SUMA=12, OP_RESTA=13, OP_MULT=14, OP_DIV=15, 
		WITH=16, INTO=17, OP_ASIG=18, OP_MAY=19, OP_MEN=20, OP_MAY_IG=21, OP_MEN_IG=22, 
		OP_COMPA=23, OP_INCREMENT=24, OP_DIFERENTE=25, PAR_IZ=26, PAR_DE=27, LLAVE_IZ=28, 
		LLAVE_DE=29, FIN_INSTRUCCION=30, RANGO=31, MICROFONO=32, COMENTARIO_LINEA=33, 
		COMENTARIO_BLOQUE=34, ENT=35, FLOT=36, STR=37, ID=38, WS=39;
	public static final int
		RULE_programa = 0, RULE_instruccion = 1, RULE_expresion = 2, RULE_aritmetica = 3, 
		RULE_comparacion = 4, RULE_asignacion = 5, RULE_declaracion = 6, RULE_tipo_dato = 7, 
		RULE_incremento = 8, RULE_impresion = 9, RULE_condicional = 10, RULE_ciclo_for = 11, 
		RULE_inicializacion_for = 12, RULE_condicion_for = 13, RULE_incremento_for = 14, 
		RULE_declaracion_for = 15, RULE_bloque = 16, RULE_termino = 17, RULE_factor = 18;
	private static String[] makeRuleNames() {
		return new String[] {
			"programa", "instruccion", "expresion", "aritmetica", "comparacion", 
			"asignacion", "declaracion", "tipo_dato", "incremento", "impresion", 
			"condicional", "ciclo_for", "inicializacion_for", "condicion_for", "incremento_for", 
			"declaracion_for", "bloque", "termino", "factor"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'siOque'", "'Entons siOque'", "'Entons'", "'LoopBar'", "'queagarroyqueledigo'", 
			"'queagarrayquemedice'", "'BEAT'", "'TONE'", "'TRACK'", "'LYRICS'", null, 
			"'BLEND'", "'SUBTRACT'", "'STACK'", "'SPLIT'", "'WITH'", "'INTO'", "':'", 
			"'>'", "'<'", "'>:'", "'<:'", "'::'", "'++'", "'!/'", "'|-'", "'-|'", 
			"'['", "']'", "'$'", "'..'", "'!'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "IF", "ELSE_IF", "ELSE", "FOR", "PRINT", "SCANNER", "T_ENT", "T_FLOT", 
			"T_BOOL", "T_STR", "BOOL", "OP_SUMA", "OP_RESTA", "OP_MULT", "OP_DIV", 
			"WITH", "INTO", "OP_ASIG", "OP_MAY", "OP_MEN", "OP_MAY_IG", "OP_MEN_IG", 
			"OP_COMPA", "OP_INCREMENT", "OP_DIFERENTE", "PAR_IZ", "PAR_DE", "LLAVE_IZ", 
			"LLAVE_DE", "FIN_INSTRUCCION", "RANGO", "MICROFONO", "COMENTARIO_LINEA", 
			"COMENTARIO_BLOQUE", "ENT", "FLOT", "STR", "ID", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "anestesia.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public anestesiaParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	public static class ProgramaContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(anestesiaParser.EOF, 0); }
		public List<InstruccionContext> instruccion() {
			return getRuleContexts(InstruccionContext.class);
		}
		public InstruccionContext instruccion(int i) {
			return getRuleContext(InstruccionContext.class,i);
		}
		public ProgramaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programa; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterPrograma(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitPrograma(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitPrograma(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramaContext programa() throws RecognitionException {
		ProgramaContext _localctx = new ProgramaContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_programa);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(41);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << FOR) | (1L << PRINT) | (1L << T_ENT) | (1L << T_FLOT) | (1L << T_BOOL) | (1L << T_STR) | (1L << BOOL) | (1L << PAR_IZ) | (1L << ENT) | (1L << FLOT) | (1L << STR) | (1L << ID))) != 0)) {
				{
				{
				setState(38);
				instruccion();
				}
				}
				setState(43);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(44);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class InstruccionContext extends ParserRuleContext {
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode FIN_INSTRUCCION() { return getToken(anestesiaParser.FIN_INSTRUCCION, 0); }
		public AsignacionContext asignacion() {
			return getRuleContext(AsignacionContext.class,0);
		}
		public CondicionalContext condicional() {
			return getRuleContext(CondicionalContext.class,0);
		}
		public DeclaracionContext declaracion() {
			return getRuleContext(DeclaracionContext.class,0);
		}
		public IncrementoContext incremento() {
			return getRuleContext(IncrementoContext.class,0);
		}
		public ImpresionContext impresion() {
			return getRuleContext(ImpresionContext.class,0);
		}
		public Ciclo_forContext ciclo_for() {
			return getRuleContext(Ciclo_forContext.class,0);
		}
		public InstruccionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruccion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterInstruccion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitInstruccion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitInstruccion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstruccionContext instruccion() throws RecognitionException {
		InstruccionContext _localctx = new InstruccionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_instruccion);
		int _la;
		try {
			setState(59);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(46);
				expresion();
				setState(48);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==FIN_INSTRUCCION) {
					{
					setState(47);
					match(FIN_INSTRUCCION);
					}
				}

				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(50);
				asignacion();
				setState(52);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==FIN_INSTRUCCION) {
					{
					setState(51);
					match(FIN_INSTRUCCION);
					}
				}

				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(54);
				condicional();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(55);
				declaracion();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(56);
				incremento();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(57);
				impresion();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(58);
				ciclo_for();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ExpresionContext extends ParserRuleContext {
		public AritmeticaContext aritmetica() {
			return getRuleContext(AritmeticaContext.class,0);
		}
		public ComparacionContext comparacion() {
			return getRuleContext(ComparacionContext.class,0);
		}
		public ExpresionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expresion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterExpresion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitExpresion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitExpresion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpresionContext expresion() throws RecognitionException {
		ExpresionContext _localctx = new ExpresionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_expresion);
		try {
			setState(63);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(61);
				aritmetica();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(62);
				comparacion();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class AritmeticaContext extends ParserRuleContext {
		public List<TerminoContext> termino() {
			return getRuleContexts(TerminoContext.class);
		}
		public TerminoContext termino(int i) {
			return getRuleContext(TerminoContext.class,i);
		}
		public List<TerminalNode> OP_SUMA() { return getTokens(anestesiaParser.OP_SUMA); }
		public TerminalNode OP_SUMA(int i) {
			return getToken(anestesiaParser.OP_SUMA, i);
		}
		public List<TerminalNode> OP_RESTA() { return getTokens(anestesiaParser.OP_RESTA); }
		public TerminalNode OP_RESTA(int i) {
			return getToken(anestesiaParser.OP_RESTA, i);
		}
		public AritmeticaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_aritmetica; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterAritmetica(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitAritmetica(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitAritmetica(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AritmeticaContext aritmetica() throws RecognitionException {
		AritmeticaContext _localctx = new AritmeticaContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_aritmetica);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(65);
			termino();
			setState(70);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==OP_SUMA || _la==OP_RESTA) {
				{
				{
				setState(66);
				_la = _input.LA(1);
				if ( !(_la==OP_SUMA || _la==OP_RESTA) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(67);
				termino();
				}
				}
				setState(72);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ComparacionContext extends ParserRuleContext {
		public List<AritmeticaContext> aritmetica() {
			return getRuleContexts(AritmeticaContext.class);
		}
		public AritmeticaContext aritmetica(int i) {
			return getRuleContext(AritmeticaContext.class,i);
		}
		public TerminalNode OP_MAY() { return getToken(anestesiaParser.OP_MAY, 0); }
		public TerminalNode OP_MEN() { return getToken(anestesiaParser.OP_MEN, 0); }
		public TerminalNode OP_MAY_IG() { return getToken(anestesiaParser.OP_MAY_IG, 0); }
		public TerminalNode OP_MEN_IG() { return getToken(anestesiaParser.OP_MEN_IG, 0); }
		public TerminalNode OP_COMPA() { return getToken(anestesiaParser.OP_COMPA, 0); }
		public ComparacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comparacion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterComparacion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitComparacion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitComparacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComparacionContext comparacion() throws RecognitionException {
		ComparacionContext _localctx = new ComparacionContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_comparacion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			aritmetica();
			setState(74);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << OP_MAY) | (1L << OP_MEN) | (1L << OP_MAY_IG) | (1L << OP_MEN_IG) | (1L << OP_COMPA))) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(75);
			aritmetica();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class AsignacionContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(anestesiaParser.ID, 0); }
		public TerminalNode OP_ASIG() { return getToken(anestesiaParser.OP_ASIG, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public AsignacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignacion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterAsignacion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitAsignacion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsignacionContext asignacion() throws RecognitionException {
		AsignacionContext _localctx = new AsignacionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_asignacion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(77);
			match(ID);
			setState(78);
			match(OP_ASIG);
			setState(79);
			expresion();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class DeclaracionContext extends ParserRuleContext {
		public Tipo_datoContext tipo_dato() {
			return getRuleContext(Tipo_datoContext.class,0);
		}
		public TerminalNode ID() { return getToken(anestesiaParser.ID, 0); }
		public TerminalNode FIN_INSTRUCCION() { return getToken(anestesiaParser.FIN_INSTRUCCION, 0); }
		public TerminalNode OP_ASIG() { return getToken(anestesiaParser.OP_ASIG, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public DeclaracionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterDeclaracion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitDeclaracion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitDeclaracion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclaracionContext declaracion() throws RecognitionException {
		DeclaracionContext _localctx = new DeclaracionContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_declaracion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(81);
			tipo_dato();
			setState(82);
			match(ID);
			setState(85);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OP_ASIG) {
				{
				setState(83);
				match(OP_ASIG);
				setState(84);
				expresion();
				}
			}

			setState(87);
			match(FIN_INSTRUCCION);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Tipo_datoContext extends ParserRuleContext {
		public TerminalNode T_ENT() { return getToken(anestesiaParser.T_ENT, 0); }
		public TerminalNode T_FLOT() { return getToken(anestesiaParser.T_FLOT, 0); }
		public TerminalNode T_BOOL() { return getToken(anestesiaParser.T_BOOL, 0); }
		public TerminalNode T_STR() { return getToken(anestesiaParser.T_STR, 0); }
		public Tipo_datoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipo_dato; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterTipo_dato(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitTipo_dato(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitTipo_dato(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Tipo_datoContext tipo_dato() throws RecognitionException {
		Tipo_datoContext _localctx = new Tipo_datoContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_tipo_dato);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(89);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << T_ENT) | (1L << T_FLOT) | (1L << T_BOOL) | (1L << T_STR))) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class IncrementoContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(anestesiaParser.ID, 0); }
		public TerminalNode OP_INCREMENT() { return getToken(anestesiaParser.OP_INCREMENT, 0); }
		public TerminalNode FIN_INSTRUCCION() { return getToken(anestesiaParser.FIN_INSTRUCCION, 0); }
		public IncrementoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_incremento; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterIncremento(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitIncremento(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitIncremento(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IncrementoContext incremento() throws RecognitionException {
		IncrementoContext _localctx = new IncrementoContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_incremento);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(91);
			match(ID);
			setState(92);
			match(OP_INCREMENT);
			setState(93);
			match(FIN_INSTRUCCION);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class ImpresionContext extends ParserRuleContext {
		public TerminalNode PRINT() { return getToken(anestesiaParser.PRINT, 0); }
		public TerminalNode PAR_IZ() { return getToken(anestesiaParser.PAR_IZ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAR_DE() { return getToken(anestesiaParser.PAR_DE, 0); }
		public TerminalNode FIN_INSTRUCCION() { return getToken(anestesiaParser.FIN_INSTRUCCION, 0); }
		public ImpresionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_impresion; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterImpresion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitImpresion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitImpresion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImpresionContext impresion() throws RecognitionException {
		ImpresionContext _localctx = new ImpresionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_impresion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(95);
			match(PRINT);
			setState(96);
			match(PAR_IZ);
			setState(97);
			expresion();
			setState(98);
			match(PAR_DE);
			setState(99);
			match(FIN_INSTRUCCION);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class CondicionalContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(anestesiaParser.IF, 0); }
		public List<TerminalNode> PAR_IZ() { return getTokens(anestesiaParser.PAR_IZ); }
		public TerminalNode PAR_IZ(int i) {
			return getToken(anestesiaParser.PAR_IZ, i);
		}
		public List<ComparacionContext> comparacion() {
			return getRuleContexts(ComparacionContext.class);
		}
		public ComparacionContext comparacion(int i) {
			return getRuleContext(ComparacionContext.class,i);
		}
		public List<TerminalNode> PAR_DE() { return getTokens(anestesiaParser.PAR_DE); }
		public TerminalNode PAR_DE(int i) {
			return getToken(anestesiaParser.PAR_DE, i);
		}
		public List<BloqueContext> bloque() {
			return getRuleContexts(BloqueContext.class);
		}
		public BloqueContext bloque(int i) {
			return getRuleContext(BloqueContext.class,i);
		}
		public List<TerminalNode> ELSE_IF() { return getTokens(anestesiaParser.ELSE_IF); }
		public TerminalNode ELSE_IF(int i) {
			return getToken(anestesiaParser.ELSE_IF, i);
		}
		public TerminalNode ELSE() { return getToken(anestesiaParser.ELSE, 0); }
		public CondicionalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicional; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterCondicional(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitCondicional(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitCondicional(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionalContext condicional() throws RecognitionException {
		CondicionalContext _localctx = new CondicionalContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_condicional);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(101);
			match(IF);
			setState(102);
			match(PAR_IZ);
			setState(103);
			comparacion();
			setState(104);
			match(PAR_DE);
			setState(105);
			bloque();
			setState(114);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ELSE_IF) {
				{
				{
				setState(106);
				match(ELSE_IF);
				setState(107);
				match(PAR_IZ);
				setState(108);
				comparacion();
				setState(109);
				match(PAR_DE);
				setState(110);
				bloque();
				}
				}
				setState(116);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(119);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(117);
				match(ELSE);
				setState(118);
				bloque();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Ciclo_forContext extends ParserRuleContext {
		public TerminalNode FOR() { return getToken(anestesiaParser.FOR, 0); }
		public TerminalNode PAR_IZ() { return getToken(anestesiaParser.PAR_IZ, 0); }
		public Inicializacion_forContext inicializacion_for() {
			return getRuleContext(Inicializacion_forContext.class,0);
		}
		public List<TerminalNode> FIN_INSTRUCCION() { return getTokens(anestesiaParser.FIN_INSTRUCCION); }
		public TerminalNode FIN_INSTRUCCION(int i) {
			return getToken(anestesiaParser.FIN_INSTRUCCION, i);
		}
		public Condicion_forContext condicion_for() {
			return getRuleContext(Condicion_forContext.class,0);
		}
		public Incremento_forContext incremento_for() {
			return getRuleContext(Incremento_forContext.class,0);
		}
		public TerminalNode PAR_DE() { return getToken(anestesiaParser.PAR_DE, 0); }
		public BloqueContext bloque() {
			return getRuleContext(BloqueContext.class,0);
		}
		public Ciclo_forContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ciclo_for; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterCiclo_for(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitCiclo_for(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitCiclo_for(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Ciclo_forContext ciclo_for() throws RecognitionException {
		Ciclo_forContext _localctx = new Ciclo_forContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_ciclo_for);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(121);
			match(FOR);
			setState(122);
			match(PAR_IZ);
			setState(123);
			inicializacion_for();
			setState(124);
			match(FIN_INSTRUCCION);
			setState(125);
			condicion_for();
			setState(126);
			match(FIN_INSTRUCCION);
			setState(127);
			incremento_for();
			setState(128);
			match(PAR_DE);
			setState(129);
			bloque();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Inicializacion_forContext extends ParserRuleContext {
		public Declaracion_forContext declaracion_for() {
			return getRuleContext(Declaracion_forContext.class,0);
		}
		public AsignacionContext asignacion() {
			return getRuleContext(AsignacionContext.class,0);
		}
		public Inicializacion_forContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inicializacion_for; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterInicializacion_for(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitInicializacion_for(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitInicializacion_for(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Inicializacion_forContext inicializacion_for() throws RecognitionException {
		Inicializacion_forContext _localctx = new Inicializacion_forContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_inicializacion_for);
		try {
			setState(134);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T_ENT:
			case T_FLOT:
			case T_BOOL:
			case T_STR:
				enterOuterAlt(_localctx, 1);
				{
				setState(131);
				declaracion_for();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(132);
				asignacion();
				}
				break;
			case FIN_INSTRUCCION:
				enterOuterAlt(_localctx, 3);
				{
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Condicion_forContext extends ParserRuleContext {
		public ComparacionContext comparacion() {
			return getRuleContext(ComparacionContext.class,0);
		}
		public Condicion_forContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicion_for; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterCondicion_for(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitCondicion_for(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitCondicion_for(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Condicion_forContext condicion_for() throws RecognitionException {
		Condicion_forContext _localctx = new Condicion_forContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_condicion_for);
		try {
			setState(138);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case BOOL:
			case PAR_IZ:
			case ENT:
			case FLOT:
			case STR:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(136);
				comparacion();
				}
				break;
			case FIN_INSTRUCCION:
				enterOuterAlt(_localctx, 2);
				{
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Incremento_forContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(anestesiaParser.ID, 0); }
		public TerminalNode OP_INCREMENT() { return getToken(anestesiaParser.OP_INCREMENT, 0); }
		public AsignacionContext asignacion() {
			return getRuleContext(AsignacionContext.class,0);
		}
		public Incremento_forContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_incremento_for; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterIncremento_for(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitIncremento_for(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitIncremento_for(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Incremento_forContext incremento_for() throws RecognitionException {
		Incremento_forContext _localctx = new Incremento_forContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_incremento_for);
		try {
			setState(144);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(140);
				match(ID);
				setState(141);
				match(OP_INCREMENT);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(142);
				asignacion();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class Declaracion_forContext extends ParserRuleContext {
		public Tipo_datoContext tipo_dato() {
			return getRuleContext(Tipo_datoContext.class,0);
		}
		public TerminalNode ID() { return getToken(anestesiaParser.ID, 0); }
		public TerminalNode OP_ASIG() { return getToken(anestesiaParser.OP_ASIG, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public Declaracion_forContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaracion_for; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterDeclaracion_for(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitDeclaracion_for(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitDeclaracion_for(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Declaracion_forContext declaracion_for() throws RecognitionException {
		Declaracion_forContext _localctx = new Declaracion_forContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_declaracion_for);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(146);
			tipo_dato();
			setState(147);
			match(ID);
			setState(150);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OP_ASIG) {
				{
				setState(148);
				match(OP_ASIG);
				setState(149);
				expresion();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class BloqueContext extends ParserRuleContext {
		public TerminalNode LLAVE_IZ() { return getToken(anestesiaParser.LLAVE_IZ, 0); }
		public TerminalNode LLAVE_DE() { return getToken(anestesiaParser.LLAVE_DE, 0); }
		public List<InstruccionContext> instruccion() {
			return getRuleContexts(InstruccionContext.class);
		}
		public InstruccionContext instruccion(int i) {
			return getRuleContext(InstruccionContext.class,i);
		}
		public BloqueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bloque; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterBloque(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitBloque(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitBloque(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BloqueContext bloque() throws RecognitionException {
		BloqueContext _localctx = new BloqueContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_bloque);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(152);
			match(LLAVE_IZ);
			setState(156);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & ((1L << IF) | (1L << FOR) | (1L << PRINT) | (1L << T_ENT) | (1L << T_FLOT) | (1L << T_BOOL) | (1L << T_STR) | (1L << BOOL) | (1L << PAR_IZ) | (1L << ENT) | (1L << FLOT) | (1L << STR) | (1L << ID))) != 0)) {
				{
				{
				setState(153);
				instruccion();
				}
				}
				setState(158);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(159);
			match(LLAVE_DE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class TerminoContext extends ParserRuleContext {
		public List<FactorContext> factor() {
			return getRuleContexts(FactorContext.class);
		}
		public FactorContext factor(int i) {
			return getRuleContext(FactorContext.class,i);
		}
		public List<TerminalNode> OP_MULT() { return getTokens(anestesiaParser.OP_MULT); }
		public TerminalNode OP_MULT(int i) {
			return getToken(anestesiaParser.OP_MULT, i);
		}
		public List<TerminalNode> OP_DIV() { return getTokens(anestesiaParser.OP_DIV); }
		public TerminalNode OP_DIV(int i) {
			return getToken(anestesiaParser.OP_DIV, i);
		}
		public TerminoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_termino; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterTermino(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitTermino(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitTermino(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TerminoContext termino() throws RecognitionException {
		TerminoContext _localctx = new TerminoContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_termino);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(161);
			factor();
			setState(166);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==OP_MULT || _la==OP_DIV) {
				{
				{
				setState(162);
				_la = _input.LA(1);
				if ( !(_la==OP_MULT || _la==OP_DIV) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(163);
				factor();
				}
				}
				setState(168);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static class FactorContext extends ParserRuleContext {
		public TerminalNode ENT() { return getToken(anestesiaParser.ENT, 0); }
		public TerminalNode FLOT() { return getToken(anestesiaParser.FLOT, 0); }
		public TerminalNode BOOL() { return getToken(anestesiaParser.BOOL, 0); }
		public TerminalNode STR() { return getToken(anestesiaParser.STR, 0); }
		public TerminalNode ID() { return getToken(anestesiaParser.ID, 0); }
		public TerminalNode PAR_IZ() { return getToken(anestesiaParser.PAR_IZ, 0); }
		public ExpresionContext expresion() {
			return getRuleContext(ExpresionContext.class,0);
		}
		public TerminalNode PAR_DE() { return getToken(anestesiaParser.PAR_DE, 0); }
		public FactorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_factor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).enterFactor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof anestesiaListener ) ((anestesiaListener)listener).exitFactor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof anestesiaVisitor ) return ((anestesiaVisitor<? extends T>)visitor).visitFactor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FactorContext factor() throws RecognitionException {
		FactorContext _localctx = new FactorContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_factor);
		try {
			setState(178);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ENT:
				enterOuterAlt(_localctx, 1);
				{
				setState(169);
				match(ENT);
				}
				break;
			case FLOT:
				enterOuterAlt(_localctx, 2);
				{
				setState(170);
				match(FLOT);
				}
				break;
			case BOOL:
				enterOuterAlt(_localctx, 3);
				{
				setState(171);
				match(BOOL);
				}
				break;
			case STR:
				enterOuterAlt(_localctx, 4);
				{
				setState(172);
				match(STR);
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 5);
				{
				setState(173);
				match(ID);
				}
				break;
			case PAR_IZ:
				enterOuterAlt(_localctx, 6);
				{
				setState(174);
				match(PAR_IZ);
				setState(175);
				expresion();
				setState(176);
				match(PAR_DE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\3)\u00b7\4\2\t\2\4"+
		"\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13\t"+
		"\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\3\2\7\2*\n\2\f\2\16\2-\13\2\3\2\3\2\3\3\3\3\5\3\63"+
		"\n\3\3\3\3\3\5\3\67\n\3\3\3\3\3\3\3\3\3\3\3\5\3>\n\3\3\4\3\4\5\4B\n\4"+
		"\3\5\3\5\3\5\7\5G\n\5\f\5\16\5J\13\5\3\6\3\6\3\6\3\6\3\7\3\7\3\7\3\7\3"+
		"\b\3\b\3\b\3\b\5\bX\n\b\3\b\3\b\3\t\3\t\3\n\3\n\3\n\3\n\3\13\3\13\3\13"+
		"\3\13\3\13\3\13\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\3\f\7\fs\n\f\f"+
		"\f\16\fv\13\f\3\f\3\f\5\fz\n\f\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r"+
		"\3\16\3\16\3\16\5\16\u0089\n\16\3\17\3\17\5\17\u008d\n\17\3\20\3\20\3"+
		"\20\3\20\5\20\u0093\n\20\3\21\3\21\3\21\3\21\5\21\u0099\n\21\3\22\3\22"+
		"\7\22\u009d\n\22\f\22\16\22\u00a0\13\22\3\22\3\22\3\23\3\23\3\23\7\23"+
		"\u00a7\n\23\f\23\16\23\u00aa\13\23\3\24\3\24\3\24\3\24\3\24\3\24\3\24"+
		"\3\24\3\24\5\24\u00b5\n\24\3\24\2\2\25\2\4\6\b\n\f\16\20\22\24\26\30\32"+
		"\34\36 \"$&\2\6\3\2\16\17\3\2\25\31\3\2\t\f\3\2\20\21\2\u00be\2+\3\2\2"+
		"\2\4=\3\2\2\2\6A\3\2\2\2\bC\3\2\2\2\nK\3\2\2\2\fO\3\2\2\2\16S\3\2\2\2"+
		"\20[\3\2\2\2\22]\3\2\2\2\24a\3\2\2\2\26g\3\2\2\2\30{\3\2\2\2\32\u0088"+
		"\3\2\2\2\34\u008c\3\2\2\2\36\u0092\3\2\2\2 \u0094\3\2\2\2\"\u009a\3\2"+
		"\2\2$\u00a3\3\2\2\2&\u00b4\3\2\2\2(*\5\4\3\2)(\3\2\2\2*-\3\2\2\2+)\3\2"+
		"\2\2+,\3\2\2\2,.\3\2\2\2-+\3\2\2\2./\7\2\2\3/\3\3\2\2\2\60\62\5\6\4\2"+
		"\61\63\7 \2\2\62\61\3\2\2\2\62\63\3\2\2\2\63>\3\2\2\2\64\66\5\f\7\2\65"+
		"\67\7 \2\2\66\65\3\2\2\2\66\67\3\2\2\2\67>\3\2\2\28>\5\26\f\29>\5\16\b"+
		"\2:>\5\22\n\2;>\5\24\13\2<>\5\30\r\2=\60\3\2\2\2=\64\3\2\2\2=8\3\2\2\2"+
		"=9\3\2\2\2=:\3\2\2\2=;\3\2\2\2=<\3\2\2\2>\5\3\2\2\2?B\5\b\5\2@B\5\n\6"+
		"\2A?\3\2\2\2A@\3\2\2\2B\7\3\2\2\2CH\5$\23\2DE\t\2\2\2EG\5$\23\2FD\3\2"+
		"\2\2GJ\3\2\2\2HF\3\2\2\2HI\3\2\2\2I\t\3\2\2\2JH\3\2\2\2KL\5\b\5\2LM\t"+
		"\3\2\2MN\5\b\5\2N\13\3\2\2\2OP\7(\2\2PQ\7\24\2\2QR\5\6\4\2R\r\3\2\2\2"+
		"ST\5\20\t\2TW\7(\2\2UV\7\24\2\2VX\5\6\4\2WU\3\2\2\2WX\3\2\2\2XY\3\2\2"+
		"\2YZ\7 \2\2Z\17\3\2\2\2[\\\t\4\2\2\\\21\3\2\2\2]^\7(\2\2^_\7\32\2\2_`"+
		"\7 \2\2`\23\3\2\2\2ab\7\7\2\2bc\7\34\2\2cd\5\6\4\2de\7\35\2\2ef\7 \2\2"+
		"f\25\3\2\2\2gh\7\3\2\2hi\7\34\2\2ij\5\n\6\2jk\7\35\2\2kt\5\"\22\2lm\7"+
		"\4\2\2mn\7\34\2\2no\5\n\6\2op\7\35\2\2pq\5\"\22\2qs\3\2\2\2rl\3\2\2\2"+
		"sv\3\2\2\2tr\3\2\2\2tu\3\2\2\2uy\3\2\2\2vt\3\2\2\2wx\7\5\2\2xz\5\"\22"+
		"\2yw\3\2\2\2yz\3\2\2\2z\27\3\2\2\2{|\7\6\2\2|}\7\34\2\2}~\5\32\16\2~\177"+
		"\7 \2\2\177\u0080\5\34\17\2\u0080\u0081\7 \2\2\u0081\u0082\5\36\20\2\u0082"+
		"\u0083\7\35\2\2\u0083\u0084\5\"\22\2\u0084\31\3\2\2\2\u0085\u0089\5 \21"+
		"\2\u0086\u0089\5\f\7\2\u0087\u0089\3\2\2\2\u0088\u0085\3\2\2\2\u0088\u0086"+
		"\3\2\2\2\u0088\u0087\3\2\2\2\u0089\33\3\2\2\2\u008a\u008d\5\n\6\2\u008b"+
		"\u008d\3\2\2\2\u008c\u008a\3\2\2\2\u008c\u008b\3\2\2\2\u008d\35\3\2\2"+
		"\2\u008e\u008f\7(\2\2\u008f\u0093\7\32\2\2\u0090\u0093\5\f\7\2\u0091\u0093"+
		"\3\2\2\2\u0092\u008e\3\2\2\2\u0092\u0090\3\2\2\2\u0092\u0091\3\2\2\2\u0093"+
		"\37\3\2\2\2\u0094\u0095\5\20\t\2\u0095\u0098\7(\2\2\u0096\u0097\7\24\2"+
		"\2\u0097\u0099\5\6\4\2\u0098\u0096\3\2\2\2\u0098\u0099\3\2\2\2\u0099!"+
		"\3\2\2\2\u009a\u009e\7\36\2\2\u009b\u009d\5\4\3\2\u009c\u009b\3\2\2\2"+
		"\u009d\u00a0\3\2\2\2\u009e\u009c\3\2\2\2\u009e\u009f\3\2\2\2\u009f\u00a1"+
		"\3\2\2\2\u00a0\u009e\3\2\2\2\u00a1\u00a2\7\37\2\2\u00a2#\3\2\2\2\u00a3"+
		"\u00a8\5&\24\2\u00a4\u00a5\t\5\2\2\u00a5\u00a7\5&\24\2\u00a6\u00a4\3\2"+
		"\2\2\u00a7\u00aa\3\2\2\2\u00a8\u00a6\3\2\2\2\u00a8\u00a9\3\2\2\2\u00a9"+
		"%\3\2\2\2\u00aa\u00a8\3\2\2\2\u00ab\u00b5\7%\2\2\u00ac\u00b5\7&\2\2\u00ad"+
		"\u00b5\7\r\2\2\u00ae\u00b5\7\'\2\2\u00af\u00b5\7(\2\2\u00b0\u00b1\7\34"+
		"\2\2\u00b1\u00b2\5\6\4\2\u00b2\u00b3\7\35\2\2\u00b3\u00b5\3\2\2\2\u00b4"+
		"\u00ab\3\2\2\2\u00b4\u00ac\3\2\2\2\u00b4\u00ad\3\2\2\2\u00b4\u00ae\3\2"+
		"\2\2\u00b4\u00af\3\2\2\2\u00b4\u00b0\3\2\2\2\u00b5\'\3\2\2\2\22+\62\66"+
		"=AHWty\u0088\u008c\u0092\u0098\u009e\u00a8\u00b4";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}