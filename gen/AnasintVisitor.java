// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/NL/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AnasintVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#functions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctions(Anasint.FunctionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#function}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunction(Anasint.FunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#precondition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrecondition(Anasint.PreconditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#postcondition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostcondition(Anasint.PostconditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#parameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameters(Anasint.ParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#input_parameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInput_parameters(Anasint.Input_parametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#output_parameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOutput_parameters(Anasint.Output_parametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#params}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParams(Anasint.ParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(Anasint.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#assertion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssertion(Anasint.AssertionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruction(Anasint.InstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#selection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelection(Anasint.SelectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#invariant}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInvariant(Anasint.InvariantContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#iteration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIteration(Anasint.IterationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#ret}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRet(Anasint.RetContext ctx);
	/**
	 * Visit a parse tree produced by the {@code logicalCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalCond(Anasint.LogicalCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code predCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPredCond(Anasint.PredCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parenCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenCond(Anasint.ParenCondContext ctx);
	/**
	 * Visit a parse tree produced by the {@code notCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotCond(Anasint.NotCondContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#predicate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPredicate(Anasint.PredicateContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#exprs}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprs(Anasint.ExprsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code infixExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInfixExpr(Anasint.InfixExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code sizeExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSizeExpr(Anasint.SizeExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code elementExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementExpr(Anasint.ElementExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code restExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRestExpr(Anasint.RestExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code numberExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberExpr(Anasint.NumberExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code funcCallExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncCallExpr(Anasint.FuncCallExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code appendExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAppendExpr(Anasint.AppendExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code listExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListExpr(Anasint.ListExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenExpr(Anasint.ParenExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code idExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdExpr(Anasint.IdExprContext ctx);
}