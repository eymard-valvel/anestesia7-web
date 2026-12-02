// Generated from anestesia7\anestesia.g4 by ANTLR 4.9.2
package anestesia7;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class anestesiaLexer extends Lexer {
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
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"IF", "ELSE_IF", "ELSE", "FOR", "PRINT", "SCANNER", "T_ENT", "T_FLOT", 
			"T_BOOL", "T_STR", "BOOL", "OP_SUMA", "OP_RESTA", "OP_MULT", "OP_DIV", 
			"WITH", "INTO", "OP_ASIG", "OP_MAY", "OP_MEN", "OP_MAY_IG", "OP_MEN_IG", 
			"OP_COMPA", "OP_INCREMENT", "OP_DIFERENTE", "PAR_IZ", "PAR_DE", "LLAVE_IZ", 
			"LLAVE_DE", "FIN_INSTRUCCION", "RANGO", "MICROFONO", "COMENTARIO_LINEA", 
			"COMENTARIO_BLOQUE", "ENT", "FLOT", "STR", "ID", "WS"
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


	public anestesiaLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "anestesia.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\2)\u0149\b\1\4\2\t"+
		"\2\4\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13"+
		"\t\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31"+
		"\4\32\t\32\4\33\t\33\4\34\t\34\4\35\t\35\4\36\t\36\4\37\t\37\4 \t \4!"+
		"\t!\4\"\t\"\4#\t#\4$\t$\4%\t%\4&\t&\4\'\t\'\4(\t(\3\2\3\2\3\2\3\2\3\2"+
		"\3\2\3\2\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\3\4\3"+
		"\4\3\4\3\4\3\4\3\4\3\4\3\5\3\5\3\5\3\5\3\5\3\5\3\5\3\5\3\6\3\6\3\6\3\6"+
		"\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\6\3\7\3"+
		"\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7\3\7"+
		"\3\7\3\b\3\b\3\b\3\b\3\b\3\t\3\t\3\t\3\t\3\t\3\n\3\n\3\n\3\n\3\n\3\n\3"+
		"\13\3\13\3\13\3\13\3\13\3\13\3\13\3\f\3\f\3\f\3\f\3\f\5\f\u00ba\n\f\3"+
		"\r\3\r\3\r\3\r\3\r\3\r\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3\16\3"+
		"\17\3\17\3\17\3\17\3\17\3\17\3\20\3\20\3\20\3\20\3\20\3\20\3\21\3\21\3"+
		"\21\3\21\3\21\3\22\3\22\3\22\3\22\3\22\3\23\3\23\3\24\3\24\3\25\3\25\3"+
		"\26\3\26\3\26\3\27\3\27\3\27\3\30\3\30\3\30\3\31\3\31\3\31\3\32\3\32\3"+
		"\32\3\33\3\33\3\33\3\34\3\34\3\34\3\35\3\35\3\36\3\36\3\37\3\37\3 \3 "+
		"\3 \3!\3!\3\"\3\"\3\"\3\"\7\"\u010b\n\"\f\"\16\"\u010e\13\"\3\"\3\"\3"+
		"#\3#\3#\3#\7#\u0116\n#\f#\16#\u0119\13#\3#\3#\3#\3#\3#\3$\6$\u0121\n$"+
		"\r$\16$\u0122\3%\6%\u0126\n%\r%\16%\u0127\3%\3%\6%\u012c\n%\r%\16%\u012d"+
		"\3&\3&\3&\3&\7&\u0134\n&\f&\16&\u0137\13&\3&\3&\3&\3\'\3\'\7\'\u013e\n"+
		"\'\f\'\16\'\u0141\13\'\3(\6(\u0144\n(\r(\16(\u0145\3(\3(\4\u0117\u0135"+
		"\2)\3\3\5\4\7\5\t\6\13\7\r\b\17\t\21\n\23\13\25\f\27\r\31\16\33\17\35"+
		"\20\37\21!\22#\23%\24\'\25)\26+\27-\30/\31\61\32\63\33\65\34\67\359\36"+
		";\37= ?!A\"C#E$G%I&K\'M(O)\3\2\7\4\2\f\f\17\17\3\2\62;\5\2C\\aac|\6\2"+
		"\62;C\\aac|\5\2\13\f\17\17\"\"\2\u0151\2\3\3\2\2\2\2\5\3\2\2\2\2\7\3\2"+
		"\2\2\2\t\3\2\2\2\2\13\3\2\2\2\2\r\3\2\2\2\2\17\3\2\2\2\2\21\3\2\2\2\2"+
		"\23\3\2\2\2\2\25\3\2\2\2\2\27\3\2\2\2\2\31\3\2\2\2\2\33\3\2\2\2\2\35\3"+
		"\2\2\2\2\37\3\2\2\2\2!\3\2\2\2\2#\3\2\2\2\2%\3\2\2\2\2\'\3\2\2\2\2)\3"+
		"\2\2\2\2+\3\2\2\2\2-\3\2\2\2\2/\3\2\2\2\2\61\3\2\2\2\2\63\3\2\2\2\2\65"+
		"\3\2\2\2\2\67\3\2\2\2\29\3\2\2\2\2;\3\2\2\2\2=\3\2\2\2\2?\3\2\2\2\2A\3"+
		"\2\2\2\2C\3\2\2\2\2E\3\2\2\2\2G\3\2\2\2\2I\3\2\2\2\2K\3\2\2\2\2M\3\2\2"+
		"\2\2O\3\2\2\2\3Q\3\2\2\2\5X\3\2\2\2\7f\3\2\2\2\tm\3\2\2\2\13u\3\2\2\2"+
		"\r\u0089\3\2\2\2\17\u009d\3\2\2\2\21\u00a2\3\2\2\2\23\u00a7\3\2\2\2\25"+
		"\u00ad\3\2\2\2\27\u00b9\3\2\2\2\31\u00bb\3\2\2\2\33\u00c1\3\2\2\2\35\u00ca"+
		"\3\2\2\2\37\u00d0\3\2\2\2!\u00d6\3\2\2\2#\u00db\3\2\2\2%\u00e0\3\2\2\2"+
		"\'\u00e2\3\2\2\2)\u00e4\3\2\2\2+\u00e6\3\2\2\2-\u00e9\3\2\2\2/\u00ec\3"+
		"\2\2\2\61\u00ef\3\2\2\2\63\u00f2\3\2\2\2\65\u00f5\3\2\2\2\67\u00f8\3\2"+
		"\2\29\u00fb\3\2\2\2;\u00fd\3\2\2\2=\u00ff\3\2\2\2?\u0101\3\2\2\2A\u0104"+
		"\3\2\2\2C\u0106\3\2\2\2E\u0111\3\2\2\2G\u0120\3\2\2\2I\u0125\3\2\2\2K"+
		"\u012f\3\2\2\2M\u013b\3\2\2\2O\u0143\3\2\2\2QR\7u\2\2RS\7k\2\2ST\7Q\2"+
		"\2TU\7s\2\2UV\7w\2\2VW\7g\2\2W\4\3\2\2\2XY\7G\2\2YZ\7p\2\2Z[\7v\2\2[\\"+
		"\7q\2\2\\]\7p\2\2]^\7u\2\2^_\7\"\2\2_`\7u\2\2`a\7k\2\2ab\7Q\2\2bc\7s\2"+
		"\2cd\7w\2\2de\7g\2\2e\6\3\2\2\2fg\7G\2\2gh\7p\2\2hi\7v\2\2ij\7q\2\2jk"+
		"\7p\2\2kl\7u\2\2l\b\3\2\2\2mn\7N\2\2no\7q\2\2op\7q\2\2pq\7r\2\2qr\7D\2"+
		"\2rs\7c\2\2st\7t\2\2t\n\3\2\2\2uv\7s\2\2vw\7w\2\2wx\7g\2\2xy\7c\2\2yz"+
		"\7i\2\2z{\7c\2\2{|\7t\2\2|}\7t\2\2}~\7q\2\2~\177\7{\2\2\177\u0080\7s\2"+
		"\2\u0080\u0081\7w\2\2\u0081\u0082\7g\2\2\u0082\u0083\7n\2\2\u0083\u0084"+
		"\7g\2\2\u0084\u0085\7f\2\2\u0085\u0086\7k\2\2\u0086\u0087\7i\2\2\u0087"+
		"\u0088\7q\2\2\u0088\f\3\2\2\2\u0089\u008a\7s\2\2\u008a\u008b\7w\2\2\u008b"+
		"\u008c\7g\2\2\u008c\u008d\7c\2\2\u008d\u008e\7i\2\2\u008e\u008f\7c\2\2"+
		"\u008f\u0090\7t\2\2\u0090\u0091\7t\2\2\u0091\u0092\7c\2\2\u0092\u0093"+
		"\7{\2\2\u0093\u0094\7s\2\2\u0094\u0095\7w\2\2\u0095\u0096\7g\2\2\u0096"+
		"\u0097\7o\2\2\u0097\u0098\7g\2\2\u0098\u0099\7f\2\2\u0099\u009a\7k\2\2"+
		"\u009a\u009b\7e\2\2\u009b\u009c\7g\2\2\u009c\16\3\2\2\2\u009d\u009e\7"+
		"D\2\2\u009e\u009f\7G\2\2\u009f\u00a0\7C\2\2\u00a0\u00a1\7V\2\2\u00a1\20"+
		"\3\2\2\2\u00a2\u00a3\7V\2\2\u00a3\u00a4\7Q\2\2\u00a4\u00a5\7P\2\2\u00a5"+
		"\u00a6\7G\2\2\u00a6\22\3\2\2\2\u00a7\u00a8\7V\2\2\u00a8\u00a9\7T\2\2\u00a9"+
		"\u00aa\7C\2\2\u00aa\u00ab\7E\2\2\u00ab\u00ac\7M\2\2\u00ac\24\3\2\2\2\u00ad"+
		"\u00ae\7N\2\2\u00ae\u00af\7[\2\2\u00af\u00b0\7T\2\2\u00b0\u00b1\7K\2\2"+
		"\u00b1\u00b2\7E\2\2\u00b2\u00b3\7U\2\2\u00b3\26\3\2\2\2\u00b4\u00b5\7"+
		"Q\2\2\u00b5\u00ba\7P\2\2\u00b6\u00b7\7Q\2\2\u00b7\u00b8\7H\2\2\u00b8\u00ba"+
		"\7H\2\2\u00b9\u00b4\3\2\2\2\u00b9\u00b6\3\2\2\2\u00ba\30\3\2\2\2\u00bb"+
		"\u00bc\7D\2\2\u00bc\u00bd\7N\2\2\u00bd\u00be\7G\2\2\u00be\u00bf\7P\2\2"+
		"\u00bf\u00c0\7F\2\2\u00c0\32\3\2\2\2\u00c1\u00c2\7U\2\2\u00c2\u00c3\7"+
		"W\2\2\u00c3\u00c4\7D\2\2\u00c4\u00c5\7V\2\2\u00c5\u00c6\7T\2\2\u00c6\u00c7"+
		"\7C\2\2\u00c7\u00c8\7E\2\2\u00c8\u00c9\7V\2\2\u00c9\34\3\2\2\2\u00ca\u00cb"+
		"\7U\2\2\u00cb\u00cc\7V\2\2\u00cc\u00cd\7C\2\2\u00cd\u00ce\7E\2\2\u00ce"+
		"\u00cf\7M\2\2\u00cf\36\3\2\2\2\u00d0\u00d1\7U\2\2\u00d1\u00d2\7R\2\2\u00d2"+
		"\u00d3\7N\2\2\u00d3\u00d4\7K\2\2\u00d4\u00d5\7V\2\2\u00d5 \3\2\2\2\u00d6"+
		"\u00d7\7Y\2\2\u00d7\u00d8\7K\2\2\u00d8\u00d9\7V\2\2\u00d9\u00da\7J\2\2"+
		"\u00da\"\3\2\2\2\u00db\u00dc\7K\2\2\u00dc\u00dd\7P\2\2\u00dd\u00de\7V"+
		"\2\2\u00de\u00df\7Q\2\2\u00df$\3\2\2\2\u00e0\u00e1\7<\2\2\u00e1&\3\2\2"+
		"\2\u00e2\u00e3\7@\2\2\u00e3(\3\2\2\2\u00e4\u00e5\7>\2\2\u00e5*\3\2\2\2"+
		"\u00e6\u00e7\7@\2\2\u00e7\u00e8\7<\2\2\u00e8,\3\2\2\2\u00e9\u00ea\7>\2"+
		"\2\u00ea\u00eb\7<\2\2\u00eb.\3\2\2\2\u00ec\u00ed\7<\2\2\u00ed\u00ee\7"+
		"<\2\2\u00ee\60\3\2\2\2\u00ef\u00f0\7-\2\2\u00f0\u00f1\7-\2\2\u00f1\62"+
		"\3\2\2\2\u00f2\u00f3\7#\2\2\u00f3\u00f4\7\61\2\2\u00f4\64\3\2\2\2\u00f5"+
		"\u00f6\7~\2\2\u00f6\u00f7\7/\2\2\u00f7\66\3\2\2\2\u00f8\u00f9\7/\2\2\u00f9"+
		"\u00fa\7~\2\2\u00fa8\3\2\2\2\u00fb\u00fc\7]\2\2\u00fc:\3\2\2\2\u00fd\u00fe"+
		"\7_\2\2\u00fe<\3\2\2\2\u00ff\u0100\7&\2\2\u0100>\3\2\2\2\u0101\u0102\7"+
		"\60\2\2\u0102\u0103\7\60\2\2\u0103@\3\2\2\2\u0104\u0105\7#\2\2\u0105B"+
		"\3\2\2\2\u0106\u0107\7#\2\2\u0107\u0108\7#\2\2\u0108\u010c\3\2\2\2\u0109"+
		"\u010b\n\2\2\2\u010a\u0109\3\2\2\2\u010b\u010e\3\2\2\2\u010c\u010a\3\2"+
		"\2\2\u010c\u010d\3\2\2\2\u010d\u010f\3\2\2\2\u010e\u010c\3\2\2\2\u010f"+
		"\u0110\b\"\2\2\u0110D\3\2\2\2\u0111\u0112\7\u00b2\2\2\u0112\u0113\7\u00b2"+
		"\2\2\u0113\u0117\3\2\2\2\u0114\u0116\13\2\2\2\u0115\u0114\3\2\2\2\u0116"+
		"\u0119\3\2\2\2\u0117\u0118\3\2\2\2\u0117\u0115\3\2\2\2\u0118\u011a\3\2"+
		"\2\2\u0119\u0117\3\2\2\2\u011a\u011b\7\u00b2\2\2\u011b\u011c\7\u00b2\2"+
		"\2\u011c\u011d\3\2\2\2\u011d\u011e\b#\2\2\u011eF\3\2\2\2\u011f\u0121\t"+
		"\3\2\2\u0120\u011f\3\2\2\2\u0121\u0122\3\2\2\2\u0122\u0120\3\2\2\2\u0122"+
		"\u0123\3\2\2\2\u0123H\3\2\2\2\u0124\u0126\t\3\2\2\u0125\u0124\3\2\2\2"+
		"\u0126\u0127\3\2\2\2\u0127\u0125\3\2\2\2\u0127\u0128\3\2\2\2\u0128\u0129"+
		"\3\2\2\2\u0129\u012b\7\60\2\2\u012a\u012c\t\3\2\2\u012b\u012a\3\2\2\2"+
		"\u012c\u012d\3\2\2\2\u012d\u012b\3\2\2\2\u012d\u012e\3\2\2\2\u012eJ\3"+
		"\2\2\2\u012f\u0130\7\61\2\2\u0130\u0131\7\61\2\2\u0131\u0135\3\2\2\2\u0132"+
		"\u0134\13\2\2\2\u0133\u0132\3\2\2\2\u0134\u0137\3\2\2\2\u0135\u0136\3"+
		"\2\2\2\u0135\u0133\3\2\2\2\u0136\u0138\3\2\2\2\u0137\u0135\3\2\2\2\u0138"+
		"\u0139\7^\2\2\u0139\u013a\7^\2\2\u013aL\3\2\2\2\u013b\u013f\t\4\2\2\u013c"+
		"\u013e\t\5\2\2\u013d\u013c\3\2\2\2\u013e\u0141\3\2\2\2\u013f\u013d\3\2"+
		"\2\2\u013f\u0140\3\2\2\2\u0140N\3\2\2\2\u0141\u013f\3\2\2\2\u0142\u0144"+
		"\t\6\2\2\u0143\u0142\3\2\2\2\u0144\u0145\3\2\2\2\u0145\u0143\3\2\2\2\u0145"+
		"\u0146\3\2\2\2\u0146\u0147\3\2\2\2\u0147\u0148\b(\2\2\u0148P\3\2\2\2\f"+
		"\2\u00b9\u010c\u0117\u0122\u0127\u012d\u0135\u013f\u0145\3\b\2\2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}