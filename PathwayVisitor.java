// Generated from Pathway.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link PathwayParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface PathwayVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link PathwayParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(PathwayParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link PathwayParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(PathwayParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link PathwayParser#loadStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLoadStatement(PathwayParser.LoadStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link PathwayParser#defineStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefineStatement(PathwayParser.DefineStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link PathwayParser#applyStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitApplyStatement(PathwayParser.ApplyStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link PathwayParser#auditStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAuditStatement(PathwayParser.AuditStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link PathwayParser#ruleStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRuleStatement(PathwayParser.RuleStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link PathwayParser#auditBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAuditBody(PathwayParser.AuditBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link PathwayParser#checkStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCheckStatement(PathwayParser.CheckStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link PathwayParser#useRuleStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUseRuleStatement(PathwayParser.UseRuleStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link PathwayParser#conditionalWarn}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConditionalWarn(PathwayParser.ConditionalWarnContext ctx);
}