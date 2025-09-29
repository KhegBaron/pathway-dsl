// Generated from Pathway.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class PathwayParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, BOOL=28, IDENTIFIER=29, STRING=30, NUMBER=31, 
		WS=32;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_loadStatement = 2, RULE_defineStatement = 3, 
		RULE_applyStatement = 4, RULE_auditStatement = 5, RULE_ruleStatement = 6, 
		RULE_auditBody = 7, RULE_checkStatement = 8, RULE_useRuleStatement = 9, 
		RULE_conditionalWarn = 10;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "loadStatement", "defineStatement", "applyStatement", 
			"auditStatement", "ruleStatement", "auditBody", "checkStatement", "useRuleStatement", 
			"conditionalWarn"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'load'", "'procedures'", "'patients'", "'from'", "';'", "'define'", 
			"'pathway'", "'{'", "'where'", "'=='", "'}'", "'apply'", "'to'", "'audit'", 
			"'rule'", "'check'", "'required_stages'", "':'", "'all'", "'max_gap_days'", 
			"'min_gap_days'", "'between'", "'and'", "'use'", "'if'", "'then'", "'warn'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, "BOOL", "IDENTIFIER", "STRING", "NUMBER", "WS"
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
	public String getGrammarFileName() { return "Pathway.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public PathwayParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(PathwayParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PathwayVisitor ) return ((PathwayVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(23); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(22);
				statement();
				}
				}
				setState(25); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 53314L) != 0) );
			setState(27);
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
	public static class StatementContext extends ParserRuleContext {
		public LoadStatementContext loadStatement() {
			return getRuleContext(LoadStatementContext.class,0);
		}
		public DefineStatementContext defineStatement() {
			return getRuleContext(DefineStatementContext.class,0);
		}
		public ApplyStatementContext applyStatement() {
			return getRuleContext(ApplyStatementContext.class,0);
		}
		public AuditStatementContext auditStatement() {
			return getRuleContext(AuditStatementContext.class,0);
		}
		public RuleStatementContext ruleStatement() {
			return getRuleContext(RuleStatementContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PathwayVisitor ) return ((PathwayVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(34);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__0:
				enterOuterAlt(_localctx, 1);
				{
				setState(29);
				loadStatement();
				}
				break;
			case T__5:
				enterOuterAlt(_localctx, 2);
				{
				setState(30);
				defineStatement();
				}
				break;
			case T__11:
				enterOuterAlt(_localctx, 3);
				{
				setState(31);
				applyStatement();
				}
				break;
			case T__13:
				enterOuterAlt(_localctx, 4);
				{
				setState(32);
				auditStatement();
				}
				break;
			case T__14:
				enterOuterAlt(_localctx, 5);
				{
				setState(33);
				ruleStatement();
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
	public static class LoadStatementContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(PathwayParser.STRING, 0); }
		public LoadStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_loadStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).enterLoadStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).exitLoadStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PathwayVisitor ) return ((PathwayVisitor<? extends T>)visitor).visitLoadStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LoadStatementContext loadStatement() throws RecognitionException {
		LoadStatementContext _localctx = new LoadStatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_loadStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(36);
			match(T__0);
			setState(37);
			_la = _input.LA(1);
			if ( !(_la==T__1 || _la==T__2) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(38);
			match(T__3);
			setState(39);
			match(STRING);
			setState(40);
			match(T__4);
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
	public static class DefineStatementContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(PathwayParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(PathwayParser.IDENTIFIER, i);
		}
		public TerminalNode STRING() { return getToken(PathwayParser.STRING, 0); }
		public DefineStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defineStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).enterDefineStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).exitDefineStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PathwayVisitor ) return ((PathwayVisitor<? extends T>)visitor).visitDefineStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefineStatementContext defineStatement() throws RecognitionException {
		DefineStatementContext _localctx = new DefineStatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_defineStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(42);
			match(T__5);
			setState(43);
			match(T__6);
			setState(44);
			match(IDENTIFIER);
			setState(45);
			match(T__7);
			setState(46);
			match(T__3);
			setState(47);
			match(T__1);
			setState(48);
			match(T__8);
			setState(49);
			match(IDENTIFIER);
			setState(50);
			match(T__9);
			setState(51);
			match(STRING);
			setState(52);
			match(T__4);
			setState(53);
			match(T__10);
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
	public static class ApplyStatementContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(PathwayParser.IDENTIFIER, 0); }
		public ApplyStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_applyStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).enterApplyStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).exitApplyStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PathwayVisitor ) return ((PathwayVisitor<? extends T>)visitor).visitApplyStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ApplyStatementContext applyStatement() throws RecognitionException {
		ApplyStatementContext _localctx = new ApplyStatementContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_applyStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(55);
			match(T__11);
			setState(56);
			match(T__6);
			setState(57);
			match(IDENTIFIER);
			setState(58);
			match(T__12);
			setState(59);
			match(T__2);
			setState(60);
			match(T__4);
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
	public static class AuditStatementContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(PathwayParser.IDENTIFIER, 0); }
		public List<AuditBodyContext> auditBody() {
			return getRuleContexts(AuditBodyContext.class);
		}
		public AuditBodyContext auditBody(int i) {
			return getRuleContext(AuditBodyContext.class,i);
		}
		public AuditStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_auditStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).enterAuditStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).exitAuditStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PathwayVisitor ) return ((PathwayVisitor<? extends T>)visitor).visitAuditStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AuditStatementContext auditStatement() throws RecognitionException {
		AuditStatementContext _localctx = new AuditStatementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_auditStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(62);
			match(T__13);
			setState(63);
			match(T__6);
			setState(64);
			match(IDENTIFIER);
			setState(65);
			match(T__7);
			setState(67); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(66);
				auditBody();
				}
				}
				setState(69); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 50397184L) != 0) );
			setState(71);
			match(T__10);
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
	public static class RuleStatementContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(PathwayParser.IDENTIFIER, 0); }
		public List<AuditBodyContext> auditBody() {
			return getRuleContexts(AuditBodyContext.class);
		}
		public AuditBodyContext auditBody(int i) {
			return getRuleContext(AuditBodyContext.class,i);
		}
		public RuleStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ruleStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).enterRuleStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).exitRuleStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PathwayVisitor ) return ((PathwayVisitor<? extends T>)visitor).visitRuleStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RuleStatementContext ruleStatement() throws RecognitionException {
		RuleStatementContext _localctx = new RuleStatementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_ruleStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			match(T__14);
			setState(74);
			match(IDENTIFIER);
			setState(75);
			match(T__7);
			setState(77); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(76);
				auditBody();
				}
				}
				setState(79); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 50397184L) != 0) );
			setState(81);
			match(T__10);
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
	public static class AuditBodyContext extends ParserRuleContext {
		public CheckStatementContext checkStatement() {
			return getRuleContext(CheckStatementContext.class,0);
		}
		public UseRuleStatementContext useRuleStatement() {
			return getRuleContext(UseRuleStatementContext.class,0);
		}
		public ConditionalWarnContext conditionalWarn() {
			return getRuleContext(ConditionalWarnContext.class,0);
		}
		public AuditBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_auditBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).enterAuditBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).exitAuditBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PathwayVisitor ) return ((PathwayVisitor<? extends T>)visitor).visitAuditBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AuditBodyContext auditBody() throws RecognitionException {
		AuditBodyContext _localctx = new AuditBodyContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_auditBody);
		try {
			setState(86);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__15:
				enterOuterAlt(_localctx, 1);
				{
				setState(83);
				checkStatement();
				}
				break;
			case T__23:
				enterOuterAlt(_localctx, 2);
				{
				setState(84);
				useRuleStatement();
				}
				break;
			case T__24:
				enterOuterAlt(_localctx, 3);
				{
				setState(85);
				conditionalWarn();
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
	public static class CheckStatementContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(PathwayParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(PathwayParser.IDENTIFIER, i);
		}
		public TerminalNode BOOL() { return getToken(PathwayParser.BOOL, 0); }
		public TerminalNode NUMBER() { return getToken(PathwayParser.NUMBER, 0); }
		public CheckStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_checkStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).enterCheckStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).exitCheckStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PathwayVisitor ) return ((PathwayVisitor<? extends T>)visitor).visitCheckStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CheckStatementContext checkStatement() throws RecognitionException {
		CheckStatementContext _localctx = new CheckStatementContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_checkStatement);
		int _la;
		try {
			setState(107);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(88);
				match(T__15);
				setState(89);
				match(T__16);
				setState(90);
				match(T__17);
				setState(91);
				match(T__18);
				setState(92);
				match(T__4);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(93);
				match(T__15);
				setState(94);
				match(IDENTIFIER);
				setState(95);
				match(T__17);
				setState(96);
				match(BOOL);
				setState(97);
				match(T__4);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(98);
				match(T__15);
				setState(99);
				_la = _input.LA(1);
				if ( !(_la==T__19 || _la==T__20) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(100);
				match(T__21);
				setState(101);
				match(IDENTIFIER);
				setState(102);
				match(T__22);
				setState(103);
				match(IDENTIFIER);
				setState(104);
				match(T__17);
				setState(105);
				match(NUMBER);
				setState(106);
				match(T__4);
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
	public static class UseRuleStatementContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(PathwayParser.IDENTIFIER, 0); }
		public UseRuleStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_useRuleStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).enterUseRuleStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).exitUseRuleStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PathwayVisitor ) return ((PathwayVisitor<? extends T>)visitor).visitUseRuleStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UseRuleStatementContext useRuleStatement() throws RecognitionException {
		UseRuleStatementContext _localctx = new UseRuleStatementContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_useRuleStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(109);
			match(T__23);
			setState(110);
			match(T__14);
			setState(111);
			match(IDENTIFIER);
			setState(112);
			match(T__4);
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
	public static class ConditionalWarnContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(PathwayParser.IDENTIFIER, 0); }
		public TerminalNode BOOL() { return getToken(PathwayParser.BOOL, 0); }
		public TerminalNode STRING() { return getToken(PathwayParser.STRING, 0); }
		public ConditionalWarnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_conditionalWarn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).enterConditionalWarn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PathwayListener ) ((PathwayListener)listener).exitConditionalWarn(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PathwayVisitor ) return ((PathwayVisitor<? extends T>)visitor).visitConditionalWarn(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionalWarnContext conditionalWarn() throws RecognitionException {
		ConditionalWarnContext _localctx = new ConditionalWarnContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_conditionalWarn);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(114);
			match(T__24);
			setState(115);
			match(IDENTIFIER);
			setState(116);
			match(T__9);
			setState(117);
			match(BOOL);
			setState(118);
			match(T__25);
			setState(119);
			match(T__26);
			setState(120);
			match(STRING);
			setState(121);
			match(T__4);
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
		"\u0004\u0001 |\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002"+
		"\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005"+
		"\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002\b\u0007"+
		"\b\u0002\t\u0007\t\u0002\n\u0007\n\u0001\u0000\u0004\u0000\u0018\b\u0000"+
		"\u000b\u0000\f\u0000\u0019\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001#\b\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0004\u0005D\b\u0005\u000b\u0005\f\u0005E\u0001\u0005\u0001\u0005\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0004\u0006N\b\u0006\u000b"+
		"\u0006\f\u0006O\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0003\u0007W\b\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\bl\b\b\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0000\u0000\u000b\u0000\u0002\u0004\u0006\b"+
		"\n\f\u000e\u0010\u0012\u0014\u0000\u0002\u0001\u0000\u0002\u0003\u0001"+
		"\u0000\u0014\u0015{\u0000\u0017\u0001\u0000\u0000\u0000\u0002\"\u0001"+
		"\u0000\u0000\u0000\u0004$\u0001\u0000\u0000\u0000\u0006*\u0001\u0000\u0000"+
		"\u0000\b7\u0001\u0000\u0000\u0000\n>\u0001\u0000\u0000\u0000\fI\u0001"+
		"\u0000\u0000\u0000\u000eV\u0001\u0000\u0000\u0000\u0010k\u0001\u0000\u0000"+
		"\u0000\u0012m\u0001\u0000\u0000\u0000\u0014r\u0001\u0000\u0000\u0000\u0016"+
		"\u0018\u0003\u0002\u0001\u0000\u0017\u0016\u0001\u0000\u0000\u0000\u0018"+
		"\u0019\u0001\u0000\u0000\u0000\u0019\u0017\u0001\u0000\u0000\u0000\u0019"+
		"\u001a\u0001\u0000\u0000\u0000\u001a\u001b\u0001\u0000\u0000\u0000\u001b"+
		"\u001c\u0005\u0000\u0000\u0001\u001c\u0001\u0001\u0000\u0000\u0000\u001d"+
		"#\u0003\u0004\u0002\u0000\u001e#\u0003\u0006\u0003\u0000\u001f#\u0003"+
		"\b\u0004\u0000 #\u0003\n\u0005\u0000!#\u0003\f\u0006\u0000\"\u001d\u0001"+
		"\u0000\u0000\u0000\"\u001e\u0001\u0000\u0000\u0000\"\u001f\u0001\u0000"+
		"\u0000\u0000\" \u0001\u0000\u0000\u0000\"!\u0001\u0000\u0000\u0000#\u0003"+
		"\u0001\u0000\u0000\u0000$%\u0005\u0001\u0000\u0000%&\u0007\u0000\u0000"+
		"\u0000&\'\u0005\u0004\u0000\u0000\'(\u0005\u001e\u0000\u0000()\u0005\u0005"+
		"\u0000\u0000)\u0005\u0001\u0000\u0000\u0000*+\u0005\u0006\u0000\u0000"+
		"+,\u0005\u0007\u0000\u0000,-\u0005\u001d\u0000\u0000-.\u0005\b\u0000\u0000"+
		"./\u0005\u0004\u0000\u0000/0\u0005\u0002\u0000\u000001\u0005\t\u0000\u0000"+
		"12\u0005\u001d\u0000\u000023\u0005\n\u0000\u000034\u0005\u001e\u0000\u0000"+
		"45\u0005\u0005\u0000\u000056\u0005\u000b\u0000\u00006\u0007\u0001\u0000"+
		"\u0000\u000078\u0005\f\u0000\u000089\u0005\u0007\u0000\u00009:\u0005\u001d"+
		"\u0000\u0000:;\u0005\r\u0000\u0000;<\u0005\u0003\u0000\u0000<=\u0005\u0005"+
		"\u0000\u0000=\t\u0001\u0000\u0000\u0000>?\u0005\u000e\u0000\u0000?@\u0005"+
		"\u0007\u0000\u0000@A\u0005\u001d\u0000\u0000AC\u0005\b\u0000\u0000BD\u0003"+
		"\u000e\u0007\u0000CB\u0001\u0000\u0000\u0000DE\u0001\u0000\u0000\u0000"+
		"EC\u0001\u0000\u0000\u0000EF\u0001\u0000\u0000\u0000FG\u0001\u0000\u0000"+
		"\u0000GH\u0005\u000b\u0000\u0000H\u000b\u0001\u0000\u0000\u0000IJ\u0005"+
		"\u000f\u0000\u0000JK\u0005\u001d\u0000\u0000KM\u0005\b\u0000\u0000LN\u0003"+
		"\u000e\u0007\u0000ML\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000"+
		"OM\u0001\u0000\u0000\u0000OP\u0001\u0000\u0000\u0000PQ\u0001\u0000\u0000"+
		"\u0000QR\u0005\u000b\u0000\u0000R\r\u0001\u0000\u0000\u0000SW\u0003\u0010"+
		"\b\u0000TW\u0003\u0012\t\u0000UW\u0003\u0014\n\u0000VS\u0001\u0000\u0000"+
		"\u0000VT\u0001\u0000\u0000\u0000VU\u0001\u0000\u0000\u0000W\u000f\u0001"+
		"\u0000\u0000\u0000XY\u0005\u0010\u0000\u0000YZ\u0005\u0011\u0000\u0000"+
		"Z[\u0005\u0012\u0000\u0000[\\\u0005\u0013\u0000\u0000\\l\u0005\u0005\u0000"+
		"\u0000]^\u0005\u0010\u0000\u0000^_\u0005\u001d\u0000\u0000_`\u0005\u0012"+
		"\u0000\u0000`a\u0005\u001c\u0000\u0000al\u0005\u0005\u0000\u0000bc\u0005"+
		"\u0010\u0000\u0000cd\u0007\u0001\u0000\u0000de\u0005\u0016\u0000\u0000"+
		"ef\u0005\u001d\u0000\u0000fg\u0005\u0017\u0000\u0000gh\u0005\u001d\u0000"+
		"\u0000hi\u0005\u0012\u0000\u0000ij\u0005\u001f\u0000\u0000jl\u0005\u0005"+
		"\u0000\u0000kX\u0001\u0000\u0000\u0000k]\u0001\u0000\u0000\u0000kb\u0001"+
		"\u0000\u0000\u0000l\u0011\u0001\u0000\u0000\u0000mn\u0005\u0018\u0000"+
		"\u0000no\u0005\u000f\u0000\u0000op\u0005\u001d\u0000\u0000pq\u0005\u0005"+
		"\u0000\u0000q\u0013\u0001\u0000\u0000\u0000rs\u0005\u0019\u0000\u0000"+
		"st\u0005\u001d\u0000\u0000tu\u0005\n\u0000\u0000uv\u0005\u001c\u0000\u0000"+
		"vw\u0005\u001a\u0000\u0000wx\u0005\u001b\u0000\u0000xy\u0005\u001e\u0000"+
		"\u0000yz\u0005\u0005\u0000\u0000z\u0015\u0001\u0000\u0000\u0000\u0006"+
		"\u0019\"EOVk";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}