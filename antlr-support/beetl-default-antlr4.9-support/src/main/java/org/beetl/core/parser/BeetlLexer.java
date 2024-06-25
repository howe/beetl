// Generated from BeetlLexer.g4 by ANTLR 4.9.2
package org.beetl.core.parser;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class BeetlLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.9.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		If=1, For=2, Elsefor=3, Else=4, While=5, Switch=6, Select=7, Return=8, 
		Break=9, Continue=10, Var=11, Directive=12, Case=13, Default=14, Try=15, 
		Catch=16, Ajax=17, Fragment=18, LEFT_BRACE=19, RIGHT_BRACE=20, LEFT_PAR=21, 
		RIGHT_PAR=22, LEFT_SQBR=23, RIGHT_SQBR=24, INCREASE=25, DECREASE=26, VIRTUAL=27, 
		ADD=28, MIN=29, MUlTIP=30, DIV=31, MOD=32, EQUAL=33, NOT_EQUAL=34, IGNORE_EQUAL=35, 
		ASSIN=36, LARGE_EQUAL=37, LARGE=38, LESS_EQUAL=39, LESS=40, NOT=41, AND=42, 
		OR=43, QUESTOIN=44, AT=45, NULL=46, TRUE=47, FALSE=48, END=49, COMMA=50, 
		COLON=51, PERIOD=52, FOR_IN=53, LEFT_TOKEN=54, LEFT_TOKEN2=55, RIGHT_TOKEN=56, 
		LEFT_TEXT_TOKEN=57, HexLiteral=58, DecimalLiteral=59, OctalLiteral=60, 
		FloatingPointLiteral=61, StringLiteral=62, Identifier=63, WS=64, LINE_COMMENT=65, 
		COMMENT=66;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"If", "For", "Elsefor", "Else", "While", "Switch", "Select", "Return", 
			"Break", "Continue", "Var", "Directive", "Case", "Default", "Try", "Catch", 
			"Ajax", "Fragment", "LEFT_BRACE", "RIGHT_BRACE", "LEFT_PAR", "RIGHT_PAR", 
			"LEFT_SQBR", "RIGHT_SQBR", "INCREASE", "DECREASE", "VIRTUAL", "ADD", 
			"MIN", "MUlTIP", "DIV", "MOD", "EQUAL", "NOT_EQUAL", "IGNORE_EQUAL", 
			"ASSIN", "LARGE_EQUAL", "LARGE", "LESS_EQUAL", "LESS", "NOT", "AND", 
			"OR", "QUESTOIN", "AT", "NULL", "TRUE", "FALSE", "END", "COMMA", "COLON", 
			"PERIOD", "FOR_IN", "LEFT_TOKEN", "LEFT_TOKEN2", "RIGHT_TOKEN", "LEFT_TEXT_TOKEN", 
			"HexLiteral", "DecimalLiteral", "OctalLiteral", "HexDigit", "IntegerTypeSuffix", 
			"FloatingPointLiteral", "Exponent", "FloatTypeSuffix", "StringLiteral", 
			"EscapeSequence", "OctalEscape", "UnicodeEscape", "Identifier", "Letter", 
			"JavaIDDigit", "WS", "LINE_COMMENT", "COMMENT"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'if'", "'for'", "'elsefor'", "'else'", "'while'", "'switch'", 
			"'select'", "'return'", "'break'", "'continue'", "'var'", null, "'case'", 
			"'default'", "'try'", "'catch'", "'#ajax'", "'#fragment'", "'{'", "'}'", 
			"'('", "')'", "'['", "']'", "'++'", "'--'", "'.~'", "'+'", "'-'", "'*'", 
			"'/'", "'%'", "'=='", "'!='", "'=~'", "'='", "'>='", "'>'", "'<='", "'<'", 
			"'!'", "'&&'", "'||'", "'?'", "'@'", "'null'", "'true'", "'false'", "';'", 
			"','", "':'", "'.'", "'in'", "'<~'", "'<#'", "'~>'", "'<^'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "If", "For", "Elsefor", "Else", "While", "Switch", "Select", "Return", 
			"Break", "Continue", "Var", "Directive", "Case", "Default", "Try", "Catch", 
			"Ajax", "Fragment", "LEFT_BRACE", "RIGHT_BRACE", "LEFT_PAR", "RIGHT_PAR", 
			"LEFT_SQBR", "RIGHT_SQBR", "INCREASE", "DECREASE", "VIRTUAL", "ADD", 
			"MIN", "MUlTIP", "DIV", "MOD", "EQUAL", "NOT_EQUAL", "IGNORE_EQUAL", 
			"ASSIN", "LARGE_EQUAL", "LARGE", "LESS_EQUAL", "LESS", "NOT", "AND", 
			"OR", "QUESTOIN", "AT", "NULL", "TRUE", "FALSE", "END", "COMMA", "COLON", 
			"PERIOD", "FOR_IN", "LEFT_TOKEN", "LEFT_TOKEN2", "RIGHT_TOKEN", "LEFT_TEXT_TOKEN", 
			"HexLiteral", "DecimalLiteral", "OctalLiteral", "FloatingPointLiteral", 
			"StringLiteral", "Identifier", "WS", "LINE_COMMENT", "COMMENT"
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


		public void notifyListeners(LexerNoViableAltException e) {
			String text = _input.getText(Interval.of(_tokenStartCharIndex, _input.index()));		
			ANTLRErrorListener listener = getErrorListenerDispatch();
			listener.syntaxError(this, null, _tokenStartLine, _tokenStartCharPositionInLine, text, e);
		}


	public BeetlLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "BeetlLexer.g4"; }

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
		"\3\u608b\ua72a\u8133\ub9ed\u417c\u3be7\u7786\u5964\2D\u0275\b\1\4\2\t"+
		"\2\4\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4\13"+
		"\t\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22\t\22"+
		"\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31\t\31"+
		"\4\32\t\32\4\33\t\33\4\34\t\34\4\35\t\35\4\36\t\36\4\37\t\37\4 \t \4!"+
		"\t!\4\"\t\"\4#\t#\4$\t$\4%\t%\4&\t&\4\'\t\'\4(\t(\4)\t)\4*\t*\4+\t+\4"+
		",\t,\4-\t-\4.\t.\4/\t/\4\60\t\60\4\61\t\61\4\62\t\62\4\63\t\63\4\64\t"+
		"\64\4\65\t\65\4\66\t\66\4\67\t\67\48\t8\49\t9\4:\t:\4;\t;\4<\t<\4=\t="+
		"\4>\t>\4?\t?\4@\t@\4A\tA\4B\tB\4C\tC\4D\tD\4E\tE\4F\tF\4G\tG\4H\tH\4I"+
		"\tI\4J\tJ\4K\tK\4L\tL\3\2\3\2\3\2\3\3\3\3\3\3\3\3\3\4\3\4\3\4\3\4\3\4"+
		"\3\4\3\4\3\4\3\5\3\5\3\5\3\5\3\5\3\6\3\6\3\6\3\6\3\6\3\6\3\7\3\7\3\7\3"+
		"\7\3\7\3\7\3\7\3\b\3\b\3\b\3\b\3\b\3\b\3\b\3\t\3\t\3\t\3\t\3\t\3\t\3\t"+
		"\3\n\3\n\3\n\3\n\3\n\3\n\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13\3\13"+
		"\3\f\3\f\3\f\3\f\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3\r\3"+
		"\r\3\r\3\r\3\r\3\r\5\r\u00ee\n\r\3\16\3\16\3\16\3\16\3\16\3\17\3\17\3"+
		"\17\3\17\3\17\3\17\3\17\3\17\3\20\3\20\3\20\3\20\3\21\3\21\3\21\3\21\3"+
		"\21\3\21\3\22\3\22\3\22\3\22\3\22\3\22\3\23\3\23\3\23\3\23\3\23\3\23\3"+
		"\23\3\23\3\23\3\23\3\24\3\24\3\25\3\25\3\26\3\26\3\27\3\27\3\30\3\30\3"+
		"\31\3\31\3\32\3\32\3\32\3\33\3\33\3\33\3\34\3\34\3\34\3\35\3\35\3\36\3"+
		"\36\3\37\3\37\3 \3 \3!\3!\3\"\3\"\3\"\3#\3#\3#\3$\3$\3$\3%\3%\3&\3&\3"+
		"&\3\'\3\'\3(\3(\3(\3)\3)\3*\3*\3+\3+\3+\3,\3,\3,\3-\3-\3.\3.\3/\3/\3/"+
		"\3/\3/\3\60\3\60\3\60\3\60\3\60\3\61\3\61\3\61\3\61\3\61\3\61\3\62\3\62"+
		"\3\63\3\63\3\64\3\64\3\65\3\65\3\66\3\66\3\66\3\67\3\67\3\67\38\38\38"+
		"\39\39\39\3:\3:\3:\3;\3;\3;\6;\u0181\n;\r;\16;\u0182\3;\5;\u0186\n;\3"+
		"<\3<\3<\7<\u018b\n<\f<\16<\u018e\13<\5<\u0190\n<\3<\5<\u0193\n<\3=\3="+
		"\6=\u0197\n=\r=\16=\u0198\3=\5=\u019c\n=\3>\3>\3?\3?\3@\6@\u01a3\n@\r"+
		"@\16@\u01a4\3@\3@\7@\u01a9\n@\f@\16@\u01ac\13@\3@\5@\u01af\n@\3@\5@\u01b2"+
		"\n@\3@\3@\6@\u01b6\n@\r@\16@\u01b7\3@\5@\u01bb\n@\3@\5@\u01be\n@\3@\6"+
		"@\u01c1\n@\r@\16@\u01c2\3@\3@\5@\u01c7\n@\3@\6@\u01ca\n@\r@\16@\u01cb"+
		"\3@\3@\3@\3@\3@\5@\u01d3\n@\3@\7@\u01d6\n@\f@\16@\u01d9\13@\3@\3@\7@\u01dd"+
		"\n@\f@\16@\u01e0\13@\5@\u01e2\n@\3@\3@\5@\u01e6\n@\3@\6@\u01e9\n@\r@\16"+
		"@\u01ea\3@\5@\u01ee\n@\5@\u01f0\n@\3A\3A\5A\u01f4\nA\3A\6A\u01f7\nA\r"+
		"A\16A\u01f8\3B\3B\3C\3C\3C\7C\u0200\nC\fC\16C\u0203\13C\3C\3C\3C\3C\7"+
		"C\u0209\nC\fC\16C\u020c\13C\3C\3C\3C\3C\3C\3C\7C\u0214\nC\fC\16C\u0217"+
		"\13C\3C\3C\3C\3C\3C\3C\3C\3C\7C\u0221\nC\fC\16C\u0224\13C\3C\3C\3C\5C"+
		"\u0229\nC\3D\3D\3D\3D\5D\u022f\nD\3E\3E\3E\3E\3E\3E\3E\3E\3E\5E\u023a"+
		"\nE\3F\3F\3F\3F\3F\3F\3F\3G\3G\3G\7G\u0246\nG\fG\16G\u0249\13G\3H\3H\3"+
		"I\3I\3J\6J\u0250\nJ\rJ\16J\u0251\3J\3J\3K\3K\3K\3K\7K\u025a\nK\fK\16K"+
		"\u025d\13K\3K\5K\u0260\nK\3K\3K\5K\u0264\nK\3K\3K\3L\3L\3L\3L\7L\u026c"+
		"\nL\fL\16L\u026f\13L\3L\3L\3L\3L\3L\3\u026d\2M\3\3\5\4\7\5\t\6\13\7\r"+
		"\b\17\t\21\n\23\13\25\f\27\r\31\16\33\17\35\20\37\21!\22#\23%\24\'\25"+
		")\26+\27-\30/\31\61\32\63\33\65\34\67\359\36;\37= ?!A\"C#E$G%I&K\'M(O"+
		")Q*S+U,W-Y.[/]\60_\61a\62c\63e\64g\65i\66k\67m8o9q:s;u<w=y>{\2}\2\177"+
		"?\u0081\2\u0083\2\u0085@\u0087\2\u0089\2\u008b\2\u008dA\u008f\2\u0091"+
		"\2\u0093B\u0095C\u0097D\3\2\17\4\2ZZzz\5\2\62;CHch\4\2JJjj\4\2RRrr\4\2"+
		"--//\4\2GGgg\6\2\f\f\17\17$$^^\6\2\f\f\17\17))^^\n\2$$))^^ddhhppttvv\16"+
		"\2&&C\\aac|\u00c2\u00d8\u00da\u00f8\u00fa\u2001\u3042\u3191\u3302\u3381"+
		"\u3402\u3d2f\u4e02\ua001\uf902\ufb01\21\2\62;\u0662\u066b\u06f2\u06fb"+
		"\u0968\u0971\u09e8\u09f1\u0a68\u0a71\u0ae8\u0af1\u0b68\u0b71\u0be9\u0bf1"+
		"\u0c68\u0c71\u0ce8\u0cf1\u0d68\u0d71\u0e52\u0e5b\u0ed2\u0edb\u1042\u104b"+
		"\5\2\13\f\16\17\"\"\4\2\f\f\17\17\2\u029e\2\3\3\2\2\2\2\5\3\2\2\2\2\7"+
		"\3\2\2\2\2\t\3\2\2\2\2\13\3\2\2\2\2\r\3\2\2\2\2\17\3\2\2\2\2\21\3\2\2"+
		"\2\2\23\3\2\2\2\2\25\3\2\2\2\2\27\3\2\2\2\2\31\3\2\2\2\2\33\3\2\2\2\2"+
		"\35\3\2\2\2\2\37\3\2\2\2\2!\3\2\2\2\2#\3\2\2\2\2%\3\2\2\2\2\'\3\2\2\2"+
		"\2)\3\2\2\2\2+\3\2\2\2\2-\3\2\2\2\2/\3\2\2\2\2\61\3\2\2\2\2\63\3\2\2\2"+
		"\2\65\3\2\2\2\2\67\3\2\2\2\29\3\2\2\2\2;\3\2\2\2\2=\3\2\2\2\2?\3\2\2\2"+
		"\2A\3\2\2\2\2C\3\2\2\2\2E\3\2\2\2\2G\3\2\2\2\2I\3\2\2\2\2K\3\2\2\2\2M"+
		"\3\2\2\2\2O\3\2\2\2\2Q\3\2\2\2\2S\3\2\2\2\2U\3\2\2\2\2W\3\2\2\2\2Y\3\2"+
		"\2\2\2[\3\2\2\2\2]\3\2\2\2\2_\3\2\2\2\2a\3\2\2\2\2c\3\2\2\2\2e\3\2\2\2"+
		"\2g\3\2\2\2\2i\3\2\2\2\2k\3\2\2\2\2m\3\2\2\2\2o\3\2\2\2\2q\3\2\2\2\2s"+
		"\3\2\2\2\2u\3\2\2\2\2w\3\2\2\2\2y\3\2\2\2\2\177\3\2\2\2\2\u0085\3\2\2"+
		"\2\2\u008d\3\2\2\2\2\u0093\3\2\2\2\2\u0095\3\2\2\2\2\u0097\3\2\2\2\3\u0099"+
		"\3\2\2\2\5\u009c\3\2\2\2\7\u00a0\3\2\2\2\t\u00a8\3\2\2\2\13\u00ad\3\2"+
		"\2\2\r\u00b3\3\2\2\2\17\u00ba\3\2\2\2\21\u00c1\3\2\2\2\23\u00c8\3\2\2"+
		"\2\25\u00ce\3\2\2\2\27\u00d7\3\2\2\2\31\u00ed\3\2\2\2\33\u00ef\3\2\2\2"+
		"\35\u00f4\3\2\2\2\37\u00fc\3\2\2\2!\u0100\3\2\2\2#\u0106\3\2\2\2%\u010c"+
		"\3\2\2\2\'\u0116\3\2\2\2)\u0118\3\2\2\2+\u011a\3\2\2\2-\u011c\3\2\2\2"+
		"/\u011e\3\2\2\2\61\u0120\3\2\2\2\63\u0122\3\2\2\2\65\u0125\3\2\2\2\67"+
		"\u0128\3\2\2\29\u012b\3\2\2\2;\u012d\3\2\2\2=\u012f\3\2\2\2?\u0131\3\2"+
		"\2\2A\u0133\3\2\2\2C\u0135\3\2\2\2E\u0138\3\2\2\2G\u013b\3\2\2\2I\u013e"+
		"\3\2\2\2K\u0140\3\2\2\2M\u0143\3\2\2\2O\u0145\3\2\2\2Q\u0148\3\2\2\2S"+
		"\u014a\3\2\2\2U\u014c\3\2\2\2W\u014f\3\2\2\2Y\u0152\3\2\2\2[\u0154\3\2"+
		"\2\2]\u0156\3\2\2\2_\u015b\3\2\2\2a\u0160\3\2\2\2c\u0166\3\2\2\2e\u0168"+
		"\3\2\2\2g\u016a\3\2\2\2i\u016c\3\2\2\2k\u016e\3\2\2\2m\u0171\3\2\2\2o"+
		"\u0174\3\2\2\2q\u0177\3\2\2\2s\u017a\3\2\2\2u\u017d\3\2\2\2w\u018f\3\2"+
		"\2\2y\u0194\3\2\2\2{\u019d\3\2\2\2}\u019f\3\2\2\2\177\u01ef\3\2\2\2\u0081"+
		"\u01f1\3\2\2\2\u0083\u01fa\3\2\2\2\u0085\u0228\3\2\2\2\u0087\u022e\3\2"+
		"\2\2\u0089\u0239\3\2\2\2\u008b\u023b\3\2\2\2\u008d\u0242\3\2\2\2\u008f"+
		"\u024a\3\2\2\2\u0091\u024c\3\2\2\2\u0093\u024f\3\2\2\2\u0095\u0255\3\2"+
		"\2\2\u0097\u0267\3\2\2\2\u0099\u009a\7k\2\2\u009a\u009b\7h\2\2\u009b\4"+
		"\3\2\2\2\u009c\u009d\7h\2\2\u009d\u009e\7q\2\2\u009e\u009f\7t\2\2\u009f"+
		"\6\3\2\2\2\u00a0\u00a1\7g\2\2\u00a1\u00a2\7n\2\2\u00a2\u00a3\7u\2\2\u00a3"+
		"\u00a4\7g\2\2\u00a4\u00a5\7h\2\2\u00a5\u00a6\7q\2\2\u00a6\u00a7\7t\2\2"+
		"\u00a7\b\3\2\2\2\u00a8\u00a9\7g\2\2\u00a9\u00aa\7n\2\2\u00aa\u00ab\7u"+
		"\2\2\u00ab\u00ac\7g\2\2\u00ac\n\3\2\2\2\u00ad\u00ae\7y\2\2\u00ae\u00af"+
		"\7j\2\2\u00af\u00b0\7k\2\2\u00b0\u00b1\7n\2\2\u00b1\u00b2\7g\2\2\u00b2"+
		"\f\3\2\2\2\u00b3\u00b4\7u\2\2\u00b4\u00b5\7y\2\2\u00b5\u00b6\7k\2\2\u00b6"+
		"\u00b7\7v\2\2\u00b7\u00b8\7e\2\2\u00b8\u00b9\7j\2\2\u00b9\16\3\2\2\2\u00ba"+
		"\u00bb\7u\2\2\u00bb\u00bc\7g\2\2\u00bc\u00bd\7n\2\2\u00bd\u00be\7g\2\2"+
		"\u00be\u00bf\7e\2\2\u00bf\u00c0\7v\2\2\u00c0\20\3\2\2\2\u00c1\u00c2\7"+
		"t\2\2\u00c2\u00c3\7g\2\2\u00c3\u00c4\7v\2\2\u00c4\u00c5\7w\2\2\u00c5\u00c6"+
		"\7t\2\2\u00c6\u00c7\7p\2\2\u00c7\22\3\2\2\2\u00c8\u00c9\7d\2\2\u00c9\u00ca"+
		"\7t\2\2\u00ca\u00cb\7g\2\2\u00cb\u00cc\7c\2\2\u00cc\u00cd\7m\2\2\u00cd"+
		"\24\3\2\2\2\u00ce\u00cf\7e\2\2\u00cf\u00d0\7q\2\2\u00d0\u00d1\7p\2\2\u00d1"+
		"\u00d2\7v\2\2\u00d2\u00d3\7k\2\2\u00d3\u00d4\7p\2\2\u00d4\u00d5\7w\2\2"+
		"\u00d5\u00d6\7g\2\2\u00d6\26\3\2\2\2\u00d7\u00d8\7x\2\2\u00d8\u00d9\7"+
		"c\2\2\u00d9\u00da\7t\2\2\u00da\30\3\2\2\2\u00db\u00dc\7F\2\2\u00dc\u00dd"+
		"\7K\2\2\u00dd\u00de\7T\2\2\u00de\u00df\7G\2\2\u00df\u00e0\7E\2\2\u00e0"+
		"\u00e1\7V\2\2\u00e1\u00e2\7K\2\2\u00e2\u00e3\7X\2\2\u00e3\u00ee\7G\2\2"+
		"\u00e4\u00e5\7f\2\2\u00e5\u00e6\7k\2\2\u00e6\u00e7\7t\2\2\u00e7\u00e8"+
		"\7g\2\2\u00e8\u00e9\7e\2\2\u00e9\u00ea\7v\2\2\u00ea\u00eb\7k\2\2\u00eb"+
		"\u00ec\7x\2\2\u00ec\u00ee\7g\2\2\u00ed\u00db\3\2\2\2\u00ed\u00e4\3\2\2"+
		"\2\u00ee\32\3\2\2\2\u00ef\u00f0\7e\2\2\u00f0\u00f1\7c\2\2\u00f1\u00f2"+
		"\7u\2\2\u00f2\u00f3\7g\2\2\u00f3\34\3\2\2\2\u00f4\u00f5\7f\2\2\u00f5\u00f6"+
		"\7g\2\2\u00f6\u00f7\7h\2\2\u00f7\u00f8\7c\2\2\u00f8\u00f9\7w\2\2\u00f9"+
		"\u00fa\7n\2\2\u00fa\u00fb\7v\2\2\u00fb\36\3\2\2\2\u00fc\u00fd\7v\2\2\u00fd"+
		"\u00fe\7t\2\2\u00fe\u00ff\7{\2\2\u00ff \3\2\2\2\u0100\u0101\7e\2\2\u0101"+
		"\u0102\7c\2\2\u0102\u0103\7v\2\2\u0103\u0104\7e\2\2\u0104\u0105\7j\2\2"+
		"\u0105\"\3\2\2\2\u0106\u0107\7%\2\2\u0107\u0108\7c\2\2\u0108\u0109\7l"+
		"\2\2\u0109\u010a\7c\2\2\u010a\u010b\7z\2\2\u010b$\3\2\2\2\u010c\u010d"+
		"\7%\2\2\u010d\u010e\7h\2\2\u010e\u010f\7t\2\2\u010f\u0110\7c\2\2\u0110"+
		"\u0111\7i\2\2\u0111\u0112\7o\2\2\u0112\u0113\7g\2\2\u0113\u0114\7p\2\2"+
		"\u0114\u0115\7v\2\2\u0115&\3\2\2\2\u0116\u0117\7}\2\2\u0117(\3\2\2\2\u0118"+
		"\u0119\7\177\2\2\u0119*\3\2\2\2\u011a\u011b\7*\2\2\u011b,\3\2\2\2\u011c"+
		"\u011d\7+\2\2\u011d.\3\2\2\2\u011e\u011f\7]\2\2\u011f\60\3\2\2\2\u0120"+
		"\u0121\7_\2\2\u0121\62\3\2\2\2\u0122\u0123\7-\2\2\u0123\u0124\7-\2\2\u0124"+
		"\64\3\2\2\2\u0125\u0126\7/\2\2\u0126\u0127\7/\2\2\u0127\66\3\2\2\2\u0128"+
		"\u0129\7\60\2\2\u0129\u012a\7\u0080\2\2\u012a8\3\2\2\2\u012b\u012c\7-"+
		"\2\2\u012c:\3\2\2\2\u012d\u012e\7/\2\2\u012e<\3\2\2\2\u012f\u0130\7,\2"+
		"\2\u0130>\3\2\2\2\u0131\u0132\7\61\2\2\u0132@\3\2\2\2\u0133\u0134\7\'"+
		"\2\2\u0134B\3\2\2\2\u0135\u0136\7?\2\2\u0136\u0137\7?\2\2\u0137D\3\2\2"+
		"\2\u0138\u0139\7#\2\2\u0139\u013a\7?\2\2\u013aF\3\2\2\2\u013b\u013c\7"+
		"?\2\2\u013c\u013d\7\u0080\2\2\u013dH\3\2\2\2\u013e\u013f\7?\2\2\u013f"+
		"J\3\2\2\2\u0140\u0141\7@\2\2\u0141\u0142\7?\2\2\u0142L\3\2\2\2\u0143\u0144"+
		"\7@\2\2\u0144N\3\2\2\2\u0145\u0146\7>\2\2\u0146\u0147\7?\2\2\u0147P\3"+
		"\2\2\2\u0148\u0149\7>\2\2\u0149R\3\2\2\2\u014a\u014b\7#\2\2\u014bT\3\2"+
		"\2\2\u014c\u014d\7(\2\2\u014d\u014e\7(\2\2\u014eV\3\2\2\2\u014f\u0150"+
		"\7~\2\2\u0150\u0151\7~\2\2\u0151X\3\2\2\2\u0152\u0153\7A\2\2\u0153Z\3"+
		"\2\2\2\u0154\u0155\7B\2\2\u0155\\\3\2\2\2\u0156\u0157\7p\2\2\u0157\u0158"+
		"\7w\2\2\u0158\u0159\7n\2\2\u0159\u015a\7n\2\2\u015a^\3\2\2\2\u015b\u015c"+
		"\7v\2\2\u015c\u015d\7t\2\2\u015d\u015e\7w\2\2\u015e\u015f\7g\2\2\u015f"+
		"`\3\2\2\2\u0160\u0161\7h\2\2\u0161\u0162\7c\2\2\u0162\u0163\7n\2\2\u0163"+
		"\u0164\7u\2\2\u0164\u0165\7g\2\2\u0165b\3\2\2\2\u0166\u0167\7=\2\2\u0167"+
		"d\3\2\2\2\u0168\u0169\7.\2\2\u0169f\3\2\2\2\u016a\u016b\7<\2\2\u016bh"+
		"\3\2\2\2\u016c\u016d\7\60\2\2\u016dj\3\2\2\2\u016e\u016f\7k\2\2\u016f"+
		"\u0170\7p\2\2\u0170l\3\2\2\2\u0171\u0172\7>\2\2\u0172\u0173\7\u0080\2"+
		"\2\u0173n\3\2\2\2\u0174\u0175\7>\2\2\u0175\u0176\7%\2\2\u0176p\3\2\2\2"+
		"\u0177\u0178\7\u0080\2\2\u0178\u0179\7@\2\2\u0179r\3\2\2\2\u017a\u017b"+
		"\7>\2\2\u017b\u017c\7`\2\2\u017ct\3\2\2\2\u017d\u017e\7\62\2\2\u017e\u0180"+
		"\t\2\2\2\u017f\u0181\5{>\2\u0180\u017f\3\2\2\2\u0181\u0182\3\2\2\2\u0182"+
		"\u0180\3\2\2\2\u0182\u0183\3\2\2\2\u0183\u0185\3\2\2\2\u0184\u0186\5}"+
		"?\2\u0185\u0184\3\2\2\2\u0185\u0186\3\2\2\2\u0186v\3\2\2\2\u0187\u0190"+
		"\7\62\2\2\u0188\u018c\4\63;\2\u0189\u018b\4\62;\2\u018a\u0189\3\2\2\2"+
		"\u018b\u018e\3\2\2\2\u018c\u018a\3\2\2\2\u018c\u018d\3\2\2\2\u018d\u0190"+
		"\3\2\2\2\u018e\u018c\3\2\2\2\u018f\u0187\3\2\2\2\u018f\u0188\3\2\2\2\u0190"+
		"\u0192\3\2\2\2\u0191\u0193\5}?\2\u0192\u0191\3\2\2\2\u0192\u0193\3\2\2"+
		"\2\u0193x\3\2\2\2\u0194\u0196\7\62\2\2\u0195\u0197\4\629\2\u0196\u0195"+
		"\3\2\2\2\u0197\u0198\3\2\2\2\u0198\u0196\3\2\2\2\u0198\u0199\3\2\2\2\u0199"+
		"\u019b\3\2\2\2\u019a\u019c\5}?\2\u019b\u019a\3\2\2\2\u019b\u019c\3\2\2"+
		"\2\u019cz\3\2\2\2\u019d\u019e\t\3\2\2\u019e|\3\2\2\2\u019f\u01a0\t\4\2"+
		"\2\u01a0~\3\2\2\2\u01a1\u01a3\4\62;\2\u01a2\u01a1\3\2\2\2\u01a3\u01a4"+
		"\3\2\2\2\u01a4\u01a2\3\2\2\2\u01a4\u01a5\3\2\2\2\u01a5\u01a6\3\2\2\2\u01a6"+
		"\u01aa\7\60\2\2\u01a7\u01a9\4\62;\2\u01a8\u01a7\3\2\2\2\u01a9\u01ac\3"+
		"\2\2\2\u01aa\u01a8\3\2\2\2\u01aa\u01ab\3\2\2\2\u01ab\u01ae\3\2\2\2\u01ac"+
		"\u01aa\3\2\2\2\u01ad\u01af\5\u0081A\2\u01ae\u01ad\3\2\2\2\u01ae\u01af"+
		"\3\2\2\2\u01af\u01b1\3\2\2\2\u01b0\u01b2\5\u0083B\2\u01b1\u01b0\3\2\2"+
		"\2\u01b1\u01b2\3\2\2\2\u01b2\u01f0\3\2\2\2\u01b3\u01b5\7\60\2\2\u01b4"+
		"\u01b6\4\62;\2\u01b5\u01b4\3\2\2\2\u01b6\u01b7\3\2\2\2\u01b7\u01b5\3\2"+
		"\2\2\u01b7\u01b8\3\2\2\2\u01b8\u01ba\3\2\2\2\u01b9\u01bb\5\u0081A\2\u01ba"+
		"\u01b9\3\2\2\2\u01ba\u01bb\3\2\2\2\u01bb\u01bd\3\2\2\2\u01bc\u01be\5\u0083"+
		"B\2\u01bd\u01bc\3\2\2\2\u01bd\u01be\3\2\2\2\u01be\u01f0\3\2\2\2\u01bf"+
		"\u01c1\4\62;\2\u01c0\u01bf\3\2\2\2\u01c1\u01c2\3\2\2\2\u01c2\u01c0\3\2"+
		"\2\2\u01c2\u01c3\3\2\2\2\u01c3\u01c4\3\2\2\2\u01c4\u01c6\5\u0081A\2\u01c5"+
		"\u01c7\5\u0083B\2\u01c6\u01c5\3\2\2\2\u01c6\u01c7\3\2\2\2\u01c7\u01f0"+
		"\3\2\2\2\u01c8\u01ca\4\62;\2\u01c9\u01c8\3\2\2\2\u01ca\u01cb\3\2\2\2\u01cb"+
		"\u01c9\3\2\2\2\u01cb\u01cc\3\2\2\2\u01cc\u01cd\3\2\2\2\u01cd\u01f0\5\u0083"+
		"B\2\u01ce\u01cf\7\62\2\2\u01cf\u01d3\7z\2\2\u01d0\u01d1\7\62\2\2\u01d1"+
		"\u01d3\7Z\2\2\u01d2\u01ce\3\2\2\2\u01d2\u01d0\3\2\2\2\u01d3\u01d7\3\2"+
		"\2\2\u01d4\u01d6\5{>\2\u01d5\u01d4\3\2\2\2\u01d6\u01d9\3\2\2\2\u01d7\u01d5"+
		"\3\2\2\2\u01d7\u01d8\3\2\2\2\u01d8\u01e1\3\2\2\2\u01d9\u01d7\3\2\2\2\u01da"+
		"\u01de\7\60\2\2\u01db\u01dd\5{>\2\u01dc\u01db\3\2\2\2\u01dd\u01e0\3\2"+
		"\2\2\u01de\u01dc\3\2\2\2\u01de\u01df\3\2\2\2\u01df\u01e2\3\2\2\2\u01e0"+
		"\u01de\3\2\2\2\u01e1\u01da\3\2\2\2\u01e1\u01e2\3\2\2\2\u01e2\u01e3\3\2"+
		"\2\2\u01e3\u01e5\t\5\2\2\u01e4\u01e6\t\6\2\2\u01e5\u01e4\3\2\2\2\u01e5"+
		"\u01e6\3\2\2\2\u01e6\u01e8\3\2\2\2\u01e7\u01e9\4\62;\2\u01e8\u01e7\3\2"+
		"\2\2\u01e9\u01ea\3\2\2\2\u01ea\u01e8\3\2\2\2\u01ea\u01eb\3\2\2\2\u01eb"+
		"\u01ed\3\2\2\2\u01ec\u01ee\5\u0083B\2\u01ed\u01ec\3\2\2\2\u01ed\u01ee"+
		"\3\2\2\2\u01ee\u01f0\3\2\2\2\u01ef\u01a2\3\2\2\2\u01ef\u01b3\3\2\2\2\u01ef"+
		"\u01c0\3\2\2\2\u01ef\u01c9\3\2\2\2\u01ef\u01d2\3\2\2\2\u01f0\u0080\3\2"+
		"\2\2\u01f1\u01f3\t\7\2\2\u01f2\u01f4\t\6\2\2\u01f3\u01f2\3\2\2\2\u01f3"+
		"\u01f4\3\2\2\2\u01f4\u01f6\3\2\2\2\u01f5\u01f7\4\62;\2\u01f6\u01f5\3\2"+
		"\2\2\u01f7\u01f8\3\2\2\2\u01f8\u01f6\3\2\2\2\u01f8\u01f9\3\2\2\2\u01f9"+
		"\u0082\3\2\2\2\u01fa\u01fb\t\4\2\2\u01fb\u0084\3\2\2\2\u01fc\u0201\7$"+
		"\2\2\u01fd\u0200\5\u0087D\2\u01fe\u0200\n\b\2\2\u01ff\u01fd\3\2\2\2\u01ff"+
		"\u01fe\3\2\2\2\u0200\u0203\3\2\2\2\u0201\u01ff\3\2\2\2\u0201\u0202\3\2"+
		"\2\2\u0202\u0204\3\2\2\2\u0203\u0201\3\2\2\2\u0204\u0229\7$\2\2\u0205"+
		"\u020a\7)\2\2\u0206\u0209\5\u0087D\2\u0207\u0209\n\t\2\2\u0208\u0206\3"+
		"\2\2\2\u0208\u0207\3\2\2\2\u0209\u020c\3\2\2\2\u020a\u0208\3\2\2\2\u020a"+
		"\u020b\3\2\2\2\u020b\u020d\3\2\2\2\u020c\u020a\3\2\2\2\u020d\u0229\7)"+
		"\2\2\u020e\u020f\7$\2\2\u020f\u0210\7$\2\2\u0210\u0211\7$\2\2\u0211\u0215"+
		"\3\2\2\2\u0212\u0214\13\2\2\2\u0213\u0212\3\2\2\2\u0214\u0217\3\2\2\2"+
		"\u0215\u0213\3\2\2\2\u0215\u0216\3\2\2\2\u0216\u0218\3\2\2\2\u0217\u0215"+
		"\3\2\2\2\u0218\u0219\7$\2\2\u0219\u021a\7$\2\2\u021a\u0229\7$\2\2\u021b"+
		"\u021c\7)\2\2\u021c\u021d\7)\2\2\u021d\u021e\7)\2\2\u021e\u0222\3\2\2"+
		"\2\u021f\u0221\13\2\2\2\u0220\u021f\3\2\2\2\u0221\u0224\3\2\2\2\u0222"+
		"\u0220\3\2\2\2\u0222\u0223\3\2\2\2\u0223\u0225\3\2\2\2\u0224\u0222\3\2"+
		"\2\2\u0225\u0226\7)\2\2\u0226\u0227\7)\2\2\u0227\u0229\7)\2\2\u0228\u01fc"+
		"\3\2\2\2\u0228\u0205\3\2\2\2\u0228\u020e\3\2\2\2\u0228\u021b\3\2\2\2\u0229"+
		"\u0086\3\2\2\2\u022a\u022b\7^\2\2\u022b\u022f\t\n\2\2\u022c\u022f\5\u008b"+
		"F\2\u022d\u022f\5\u0089E\2\u022e\u022a\3\2\2\2\u022e\u022c\3\2\2\2\u022e"+
		"\u022d\3\2\2\2\u022f\u0088\3\2\2\2\u0230\u0231\7^\2\2\u0231\u0232\4\62"+
		"\65\2\u0232\u0233\4\629\2\u0233\u023a\4\629\2\u0234\u0235\7^\2\2\u0235"+
		"\u0236\4\629\2\u0236\u023a\4\629\2\u0237\u0238\7^\2\2\u0238\u023a\4\62"+
		"9\2\u0239\u0230\3\2\2\2\u0239\u0234\3\2\2\2\u0239\u0237\3\2\2\2\u023a"+
		"\u008a\3\2\2\2\u023b\u023c\7^\2\2\u023c\u023d\7w\2\2\u023d\u023e\5{>\2"+
		"\u023e\u023f\5{>\2\u023f\u0240\5{>\2\u0240\u0241\5{>\2\u0241\u008c\3\2"+
		"\2\2\u0242\u0247\5\u008fH\2\u0243\u0246\5\u008fH\2\u0244\u0246\5\u0091"+
		"I\2\u0245\u0243\3\2\2\2\u0245\u0244\3\2\2\2\u0246\u0249\3\2\2\2\u0247"+
		"\u0245\3\2\2\2\u0247\u0248\3\2\2\2\u0248\u008e\3\2\2\2\u0249\u0247\3\2"+
		"\2\2\u024a\u024b\t\13\2\2\u024b\u0090\3\2\2\2\u024c\u024d\t\f\2\2\u024d"+
		"\u0092\3\2\2\2\u024e\u0250\t\r\2\2\u024f\u024e\3\2\2\2\u0250\u0251\3\2"+
		"\2\2\u0251\u024f\3\2\2\2\u0251\u0252\3\2\2\2\u0252\u0253\3\2\2\2\u0253"+
		"\u0254\bJ\2\2\u0254\u0094\3\2\2\2\u0255\u0256\7\61\2\2\u0256\u0257\7\61"+
		"\2\2\u0257\u025b\3\2\2\2\u0258\u025a\n\16\2\2\u0259\u0258\3\2\2\2\u025a"+
		"\u025d\3\2\2\2\u025b\u0259\3\2\2\2\u025b\u025c\3\2\2\2\u025c\u0263\3\2"+
		"\2\2\u025d\u025b\3\2\2\2\u025e\u0260\7\17\2\2\u025f\u025e\3\2\2\2\u025f"+
		"\u0260\3\2\2\2\u0260\u0261\3\2\2\2\u0261\u0264\7\f\2\2\u0262\u0264\7\2"+
		"\2\3\u0263\u025f\3\2\2\2\u0263\u0262\3\2\2\2\u0264\u0265\3\2\2\2\u0265"+
		"\u0266\bK\2\2\u0266\u0096\3\2\2\2\u0267\u0268\7\61\2\2\u0268\u0269\7,"+
		"\2\2\u0269\u026d\3\2\2\2\u026a\u026c\13\2\2\2\u026b\u026a\3\2\2\2\u026c"+
		"\u026f\3\2\2\2\u026d\u026e\3\2\2\2\u026d\u026b\3\2\2\2\u026e\u0270\3\2"+
		"\2\2\u026f\u026d\3\2\2\2\u0270\u0271\7,\2\2\u0271\u0272\7\61\2\2\u0272"+
		"\u0273\3\2\2\2\u0273\u0274\bL\2\2\u0274\u0098\3\2\2\2/\2\u00ed\u0182\u0185"+
		"\u018c\u018f\u0192\u0198\u019b\u01a4\u01aa\u01ae\u01b1\u01b7\u01ba\u01bd"+
		"\u01c2\u01c6\u01cb\u01d2\u01d7\u01de\u01e1\u01e5\u01ea\u01ed\u01ef\u01f3"+
		"\u01f8\u01ff\u0201\u0208\u020a\u0215\u0222\u0228\u022e\u0239\u0245\u0247"+
		"\u0251\u025b\u025f\u0263\u026d\3\b\2\2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}