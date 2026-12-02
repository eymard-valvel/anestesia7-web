// Generated from c:/Users/tmons/OneDrive/Escritorio/anestesia7/src/main/antlr4/anestesia7/anestesia.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class anestesiaParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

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

	@SuppressWarnings("CheckReturnValue")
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
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 515463188402L) != 0)) {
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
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
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 16252928L) != 0)) ) {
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
	public static class Tipo_datoContext extends ParserRuleContext {
		public TerminalNode T_ENT() { return getToken(anestesiaParser.T_ENT, 0); }
		public TerminalNode T_FLOT() { return getToken(anestesiaParser.T_FLOT, 0); }
		public TerminalNode T_BOOL() { return getToken(anestesiaParser.T_BOOL, 0); }
		public TerminalNode T_STR() { return getToken(anestesiaParser.T_STR, 0); }
		public Tipo_datoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipo_dato; }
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
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1920L) != 0)) ) {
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

	@SuppressWarnings("CheckReturnValue")
	public static class IncrementoContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(anestesiaParser.ID, 0); }
		public TerminalNode OP_INCREMENT() { return getToken(anestesiaParser.OP_INCREMENT, 0); }
		public TerminalNode FIN_INSTRUCCION() { return getToken(anestesiaParser.FIN_INSTRUCCION, 0); }
		public IncrementoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_incremento; }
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
	public static class Condicion_forContext extends ParserRuleContext {
		public ComparacionContext comparacion() {
			return getRuleContext(ComparacionContext.class,0);
		}
		public Condicion_forContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicion_for; }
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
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
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 515463188402L) != 0)) {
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

	@SuppressWarnings("CheckReturnValue")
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

	@SuppressWarnings("CheckReturnValue")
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
		"\u0004\u0001\'\u00b5\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0001\u0000\u0005\u0000(\b\u0000\n\u0000\f\u0000+\t\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0003\u00011\b\u0001\u0001\u0001"+
		"\u0001\u0001\u0003\u00015\b\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0003\u0001<\b\u0001\u0001\u0002\u0001\u0002"+
		"\u0003\u0002@\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003"+
		"E\b\u0003\n\u0003\f\u0003H\t\u0003\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006V\b\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0005\nq\b"+
		"\n\n\n\f\nt\t\n\u0001\n\u0001\n\u0003\nx\b\n\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0003\f\u0087\b\f\u0001\r\u0001"+
		"\r\u0003\r\u008b\b\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003"+
		"\u000e\u0091\b\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003"+
		"\u000f\u0097\b\u000f\u0001\u0010\u0001\u0010\u0005\u0010\u009b\b\u0010"+
		"\n\u0010\f\u0010\u009e\t\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0005\u0011\u00a5\b\u0011\n\u0011\f\u0011\u00a8\t\u0011"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0003\u0012\u00b3\b\u0012\u0001\u0012"+
		"\u0000\u0000\u0013\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014"+
		"\u0016\u0018\u001a\u001c\u001e \"$\u0000\u0004\u0001\u0000\f\r\u0001\u0000"+
		"\u0013\u0017\u0001\u0000\u0007\n\u0001\u0000\u000e\u000f\u00bc\u0000)"+
		"\u0001\u0000\u0000\u0000\u0002;\u0001\u0000\u0000\u0000\u0004?\u0001\u0000"+
		"\u0000\u0000\u0006A\u0001\u0000\u0000\u0000\bI\u0001\u0000\u0000\u0000"+
		"\nM\u0001\u0000\u0000\u0000\fQ\u0001\u0000\u0000\u0000\u000eY\u0001\u0000"+
		"\u0000\u0000\u0010[\u0001\u0000\u0000\u0000\u0012_\u0001\u0000\u0000\u0000"+
		"\u0014e\u0001\u0000\u0000\u0000\u0016y\u0001\u0000\u0000\u0000\u0018\u0086"+
		"\u0001\u0000\u0000\u0000\u001a\u008a\u0001\u0000\u0000\u0000\u001c\u0090"+
		"\u0001\u0000\u0000\u0000\u001e\u0092\u0001\u0000\u0000\u0000 \u0098\u0001"+
		"\u0000\u0000\u0000\"\u00a1\u0001\u0000\u0000\u0000$\u00b2\u0001\u0000"+
		"\u0000\u0000&(\u0003\u0002\u0001\u0000\'&\u0001\u0000\u0000\u0000(+\u0001"+
		"\u0000\u0000\u0000)\'\u0001\u0000\u0000\u0000)*\u0001\u0000\u0000\u0000"+
		"*,\u0001\u0000\u0000\u0000+)\u0001\u0000\u0000\u0000,-\u0005\u0000\u0000"+
		"\u0001-\u0001\u0001\u0000\u0000\u0000.0\u0003\u0004\u0002\u0000/1\u0005"+
		"\u001e\u0000\u00000/\u0001\u0000\u0000\u000001\u0001\u0000\u0000\u0000"+
		"1<\u0001\u0000\u0000\u000024\u0003\n\u0005\u000035\u0005\u001e\u0000\u0000"+
		"43\u0001\u0000\u0000\u000045\u0001\u0000\u0000\u00005<\u0001\u0000\u0000"+
		"\u00006<\u0003\u0014\n\u00007<\u0003\f\u0006\u00008<\u0003\u0010\b\u0000"+
		"9<\u0003\u0012\t\u0000:<\u0003\u0016\u000b\u0000;.\u0001\u0000\u0000\u0000"+
		";2\u0001\u0000\u0000\u0000;6\u0001\u0000\u0000\u0000;7\u0001\u0000\u0000"+
		"\u0000;8\u0001\u0000\u0000\u0000;9\u0001\u0000\u0000\u0000;:\u0001\u0000"+
		"\u0000\u0000<\u0003\u0001\u0000\u0000\u0000=@\u0003\u0006\u0003\u0000"+
		">@\u0003\b\u0004\u0000?=\u0001\u0000\u0000\u0000?>\u0001\u0000\u0000\u0000"+
		"@\u0005\u0001\u0000\u0000\u0000AF\u0003\"\u0011\u0000BC\u0007\u0000\u0000"+
		"\u0000CE\u0003\"\u0011\u0000DB\u0001\u0000\u0000\u0000EH\u0001\u0000\u0000"+
		"\u0000FD\u0001\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000G\u0007\u0001"+
		"\u0000\u0000\u0000HF\u0001\u0000\u0000\u0000IJ\u0003\u0006\u0003\u0000"+
		"JK\u0007\u0001\u0000\u0000KL\u0003\u0006\u0003\u0000L\t\u0001\u0000\u0000"+
		"\u0000MN\u0005&\u0000\u0000NO\u0005\u0012\u0000\u0000OP\u0003\u0004\u0002"+
		"\u0000P\u000b\u0001\u0000\u0000\u0000QR\u0003\u000e\u0007\u0000RU\u0005"+
		"&\u0000\u0000ST\u0005\u0012\u0000\u0000TV\u0003\u0004\u0002\u0000US\u0001"+
		"\u0000\u0000\u0000UV\u0001\u0000\u0000\u0000VW\u0001\u0000\u0000\u0000"+
		"WX\u0005\u001e\u0000\u0000X\r\u0001\u0000\u0000\u0000YZ\u0007\u0002\u0000"+
		"\u0000Z\u000f\u0001\u0000\u0000\u0000[\\\u0005&\u0000\u0000\\]\u0005\u0018"+
		"\u0000\u0000]^\u0005\u001e\u0000\u0000^\u0011\u0001\u0000\u0000\u0000"+
		"_`\u0005\u0005\u0000\u0000`a\u0005\u001a\u0000\u0000ab\u0003\u0004\u0002"+
		"\u0000bc\u0005\u001b\u0000\u0000cd\u0005\u001e\u0000\u0000d\u0013\u0001"+
		"\u0000\u0000\u0000ef\u0005\u0001\u0000\u0000fg\u0005\u001a\u0000\u0000"+
		"gh\u0003\b\u0004\u0000hi\u0005\u001b\u0000\u0000ir\u0003 \u0010\u0000"+
		"jk\u0005\u0002\u0000\u0000kl\u0005\u001a\u0000\u0000lm\u0003\b\u0004\u0000"+
		"mn\u0005\u001b\u0000\u0000no\u0003 \u0010\u0000oq\u0001\u0000\u0000\u0000"+
		"pj\u0001\u0000\u0000\u0000qt\u0001\u0000\u0000\u0000rp\u0001\u0000\u0000"+
		"\u0000rs\u0001\u0000\u0000\u0000sw\u0001\u0000\u0000\u0000tr\u0001\u0000"+
		"\u0000\u0000uv\u0005\u0003\u0000\u0000vx\u0003 \u0010\u0000wu\u0001\u0000"+
		"\u0000\u0000wx\u0001\u0000\u0000\u0000x\u0015\u0001\u0000\u0000\u0000"+
		"yz\u0005\u0004\u0000\u0000z{\u0005\u001a\u0000\u0000{|\u0003\u0018\f\u0000"+
		"|}\u0005\u001e\u0000\u0000}~\u0003\u001a\r\u0000~\u007f\u0005\u001e\u0000"+
		"\u0000\u007f\u0080\u0003\u001c\u000e\u0000\u0080\u0081\u0005\u001b\u0000"+
		"\u0000\u0081\u0082\u0003 \u0010\u0000\u0082\u0017\u0001\u0000\u0000\u0000"+
		"\u0083\u0087\u0003\u001e\u000f\u0000\u0084\u0087\u0003\n\u0005\u0000\u0085"+
		"\u0087\u0001\u0000\u0000\u0000\u0086\u0083\u0001\u0000\u0000\u0000\u0086"+
		"\u0084\u0001\u0000\u0000\u0000\u0086\u0085\u0001\u0000\u0000\u0000\u0087"+
		"\u0019\u0001\u0000\u0000\u0000\u0088\u008b\u0003\b\u0004\u0000\u0089\u008b"+
		"\u0001\u0000\u0000\u0000\u008a\u0088\u0001\u0000\u0000\u0000\u008a\u0089"+
		"\u0001\u0000\u0000\u0000\u008b\u001b\u0001\u0000\u0000\u0000\u008c\u008d"+
		"\u0005&\u0000\u0000\u008d\u0091\u0005\u0018\u0000\u0000\u008e\u0091\u0003"+
		"\n\u0005\u0000\u008f\u0091\u0001\u0000\u0000\u0000\u0090\u008c\u0001\u0000"+
		"\u0000\u0000\u0090\u008e\u0001\u0000\u0000\u0000\u0090\u008f\u0001\u0000"+
		"\u0000\u0000\u0091\u001d\u0001\u0000\u0000\u0000\u0092\u0093\u0003\u000e"+
		"\u0007\u0000\u0093\u0096\u0005&\u0000\u0000\u0094\u0095\u0005\u0012\u0000"+
		"\u0000\u0095\u0097\u0003\u0004\u0002\u0000\u0096\u0094\u0001\u0000\u0000"+
		"\u0000\u0096\u0097\u0001\u0000\u0000\u0000\u0097\u001f\u0001\u0000\u0000"+
		"\u0000\u0098\u009c\u0005\u001c\u0000\u0000\u0099\u009b\u0003\u0002\u0001"+
		"\u0000\u009a\u0099\u0001\u0000\u0000\u0000\u009b\u009e\u0001\u0000\u0000"+
		"\u0000\u009c\u009a\u0001\u0000\u0000\u0000\u009c\u009d\u0001\u0000\u0000"+
		"\u0000\u009d\u009f\u0001\u0000\u0000\u0000\u009e\u009c\u0001\u0000\u0000"+
		"\u0000\u009f\u00a0\u0005\u001d\u0000\u0000\u00a0!\u0001\u0000\u0000\u0000"+
		"\u00a1\u00a6\u0003$\u0012\u0000\u00a2\u00a3\u0007\u0003\u0000\u0000\u00a3"+
		"\u00a5\u0003$\u0012\u0000\u00a4\u00a2\u0001\u0000\u0000\u0000\u00a5\u00a8"+
		"\u0001\u0000\u0000\u0000\u00a6\u00a4\u0001\u0000\u0000\u0000\u00a6\u00a7"+
		"\u0001\u0000\u0000\u0000\u00a7#\u0001\u0000\u0000\u0000\u00a8\u00a6\u0001"+
		"\u0000\u0000\u0000\u00a9\u00b3\u0005#\u0000\u0000\u00aa\u00b3\u0005$\u0000"+
		"\u0000\u00ab\u00b3\u0005\u000b\u0000\u0000\u00ac\u00b3\u0005%\u0000\u0000"+
		"\u00ad\u00b3\u0005&\u0000\u0000\u00ae\u00af\u0005\u001a\u0000\u0000\u00af"+
		"\u00b0\u0003\u0004\u0002\u0000\u00b0\u00b1\u0005\u001b\u0000\u0000\u00b1"+
		"\u00b3\u0001\u0000\u0000\u0000\u00b2\u00a9\u0001\u0000\u0000\u0000\u00b2"+
		"\u00aa\u0001\u0000\u0000\u0000\u00b2\u00ab\u0001\u0000\u0000\u0000\u00b2"+
		"\u00ac\u0001\u0000\u0000\u0000\u00b2\u00ad\u0001\u0000\u0000\u0000\u00b2"+
		"\u00ae\u0001\u0000\u0000\u0000\u00b3%\u0001\u0000\u0000\u0000\u0010)0"+
		"4;?FUrw\u0086\u008a\u0090\u0096\u009c\u00a6\u00b2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}