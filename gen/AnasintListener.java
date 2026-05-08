// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/Compiler/Gemini-2.5-pro/NL/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint}.
 */
public interface AnasintListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#functions}.
	 * @param ctx the parse tree
	 */
	void enterFunctions(Anasint.FunctionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#functions}.
	 * @param ctx the parse tree
	 */
	void exitFunctions(Anasint.FunctionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#function}.
	 * @param ctx the parse tree
	 */
	void enterFunction(Anasint.FunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#function}.
	 * @param ctx the parse tree
	 */
	void exitFunction(Anasint.FunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#precondition}.
	 * @param ctx the parse tree
	 */
	void enterPrecondition(Anasint.PreconditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#precondition}.
	 * @param ctx the parse tree
	 */
	void exitPrecondition(Anasint.PreconditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#postcondition}.
	 * @param ctx the parse tree
	 */
	void enterPostcondition(Anasint.PostconditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#postcondition}.
	 * @param ctx the parse tree
	 */
	void exitPostcondition(Anasint.PostconditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#parameters}.
	 * @param ctx the parse tree
	 */
	void enterParameters(Anasint.ParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#parameters}.
	 * @param ctx the parse tree
	 */
	void exitParameters(Anasint.ParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#input_parameters}.
	 * @param ctx the parse tree
	 */
	void enterInput_parameters(Anasint.Input_parametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#input_parameters}.
	 * @param ctx the parse tree
	 */
	void exitInput_parameters(Anasint.Input_parametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#output_parameters}.
	 * @param ctx the parse tree
	 */
	void enterOutput_parameters(Anasint.Output_parametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#output_parameters}.
	 * @param ctx the parse tree
	 */
	void exitOutput_parameters(Anasint.Output_parametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#params}.
	 * @param ctx the parse tree
	 */
	void enterParams(Anasint.ParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#params}.
	 * @param ctx the parse tree
	 */
	void exitParams(Anasint.ParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(Anasint.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(Anasint.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 */
	void enterInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 */
	void exitInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#assertion}.
	 * @param ctx the parse tree
	 */
	void enterAssertion(Anasint.AssertionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#assertion}.
	 * @param ctx the parse tree
	 */
	void exitAssertion(Anasint.AssertionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#instruction}.
	 * @param ctx the parse tree
	 */
	void enterInstruction(Anasint.InstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#instruction}.
	 * @param ctx the parse tree
	 */
	void exitInstruction(Anasint.InstructionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#selection}.
	 * @param ctx the parse tree
	 */
	void enterSelection(Anasint.SelectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#selection}.
	 * @param ctx the parse tree
	 */
	void exitSelection(Anasint.SelectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#invariant}.
	 * @param ctx the parse tree
	 */
	void enterInvariant(Anasint.InvariantContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#invariant}.
	 * @param ctx the parse tree
	 */
	void exitInvariant(Anasint.InvariantContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#iteration}.
	 * @param ctx the parse tree
	 */
	void enterIteration(Anasint.IterationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#iteration}.
	 * @param ctx the parse tree
	 */
	void exitIteration(Anasint.IterationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#ret}.
	 * @param ctx the parse tree
	 */
	void enterRet(Anasint.RetContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#ret}.
	 * @param ctx the parse tree
	 */
	void exitRet(Anasint.RetContext ctx);
	/**
	 * Enter a parse tree produced by the {@code logicalCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 */
	void enterLogicalCond(Anasint.LogicalCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code logicalCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 */
	void exitLogicalCond(Anasint.LogicalCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code predCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 */
	void enterPredCond(Anasint.PredCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code predCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 */
	void exitPredCond(Anasint.PredCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parenCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 */
	void enterParenCond(Anasint.ParenCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parenCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 */
	void exitParenCond(Anasint.ParenCondContext ctx);
	/**
	 * Enter a parse tree produced by the {@code notCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 */
	void enterNotCond(Anasint.NotCondContext ctx);
	/**
	 * Exit a parse tree produced by the {@code notCond}
	 * labeled alternative in {@link Anasint#condition}.
	 * @param ctx the parse tree
	 */
	void exitNotCond(Anasint.NotCondContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#predicate}.
	 * @param ctx the parse tree
	 */
	void enterPredicate(Anasint.PredicateContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#predicate}.
	 * @param ctx the parse tree
	 */
	void exitPredicate(Anasint.PredicateContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#exprs}.
	 * @param ctx the parse tree
	 */
	void enterExprs(Anasint.ExprsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#exprs}.
	 * @param ctx the parse tree
	 */
	void exitExprs(Anasint.ExprsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code infixExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterInfixExpr(Anasint.InfixExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code infixExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitInfixExpr(Anasint.InfixExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code sizeExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterSizeExpr(Anasint.SizeExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code sizeExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitSizeExpr(Anasint.SizeExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code elementExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterElementExpr(Anasint.ElementExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code elementExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitElementExpr(Anasint.ElementExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code restExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterRestExpr(Anasint.RestExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code restExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitRestExpr(Anasint.RestExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code numberExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumberExpr(Anasint.NumberExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code numberExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumberExpr(Anasint.NumberExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code funcCallExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterFuncCallExpr(Anasint.FuncCallExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code funcCallExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitFuncCallExpr(Anasint.FuncCallExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code appendExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterAppendExpr(Anasint.AppendExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code appendExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitAppendExpr(Anasint.AppendExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code listExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterListExpr(Anasint.ListExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code listExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitListExpr(Anasint.ListExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterParenExpr(Anasint.ParenExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitParenExpr(Anasint.ParenExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code idExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void enterIdExpr(Anasint.IdExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code idExpr}
	 * labeled alternative in {@link Anasint#expr}.
	 * @param ctx the parse tree
	 */
	void exitIdExpr(Anasint.IdExprContext ctx);
}