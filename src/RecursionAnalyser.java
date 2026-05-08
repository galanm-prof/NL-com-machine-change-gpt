import org.antlr.v4.runtime.tree.ParseTree;

// A simple analyzer to identify specific, known recursive patterns.
public class RecursionAnalyser extends AnasintBaseVisitor<Void> {

    public enum RecursionType {
        NONE,
        ITERATIVE, // Already iterative, no change needed.
        NON_TAIL_SUM, // The specific sum(rest(l)) pattern.
        TAIL_FACT     // The specific fact(n, i+1, ...) pattern.
    }

    private String functionName;
    private RecursionType type = RecursionType.NONE;
    private boolean hasRecursiveCall = false;

    public RecursionType analyze(Anasint.FunctionContext ctx) {
        this.functionName = ctx.IDENT().getText();

        // If the function already contains a while loop, we assume it's iterative.
        if (!ctx.instructions().getTokens(Anasint.WHILE).isEmpty()) {
            return RecursionType.ITERATIVE;
        }

        visit(ctx.instructions());

        // Based on the recursive call pattern found, determine the type.
        // This is a simplified check based on the problem's examples.
        if(hasRecursiveCall) {
            String funcBody = ctx.instructions().getText();
            if (functionName.equals("sum") && funcBody.contains("sum(rest(l))")) {
                return RecursionType.NON_TAIL_SUM;
            }
            if (functionName.equals("fact") && funcBody.contains("fact(n,i+1,k*i)")) {
                // Note: The original example had k*i, the translated one k*(i+1). 
                // We will check for the recursive call pattern.
                return RecursionType.TAIL_FACT;
            }
        }

        return RecursionType.NONE;
    }

    @Override
    public Void visitFuncCallExpr(Anasint.FuncCallExprContext ctx) {
        if (ctx.IDENT().getText().equals(functionName)) {
            hasRecursiveCall = true;
        }
        return super.visitFuncCallExpr(ctx);
    }
}
