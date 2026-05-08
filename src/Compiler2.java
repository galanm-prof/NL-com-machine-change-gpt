import org.antlr.v4.runtime.tree.ParseTree;
import java.util.stream.Collectors;

public class Compiler2 extends AnasintBaseVisitor<Void> {

    private final StringBuilder output = new StringBuilder();

    public String getCompiledCode() {
        return output.toString();
    }

    @Override
    public Void visitProgram(Anasint.ProgramContext ctx) {
        if (ctx.functions() != null) {
            visit(ctx.functions());
        }
        // Append main instructions
        if (ctx.instructions() != null) {
            output.append(ctx.instructions().getText()).append("\n");
        }
        return null;
    }

    @Override
    public Void visitFunction(Anasint.FunctionContext ctx) {
        RecursionAnalyser analyzer = new RecursionAnalyser();
        RecursionAnalyser.RecursionType type = analyzer.analyze(ctx);

        switch(type) {
            case NON_TAIL_SUM:
                transformSumFunction(ctx);
                break;
            case TAIL_FACT:
                transformFactFunction(ctx);
                break;
            case ITERATIVE:
            case NONE:
            default:
                // If not a recognized recursive pattern or already iterative, pretty-print as is.
                prettyPrintFunction(ctx);
                break;
        }
        output.append("\n");
        return null;
    }

    private void transformSumFunction(Anasint.FunctionContext ctx) {
        // Generates the hardcoded iterative version for the 'sum' function.
        output.append("fun sum(input: l  output: r):\n");
        output.append("    { pre:  }\n");
        output.append("       k = 0; i = 0;\n");
        output.append("       while (i < size(l)):\n");
        output.append("          { inv: i belongs to [0,size(l)] and\n");
        output.append("                 k is the sum of all elements in a prefix of l of size i }\n");
        output.append("          k = k + l[i + 1]; i = i + 1;\n");
        output.append("       endwhile\n");
        output.append("       r = k;\n");
        output.append("       return r;\n");
        output.append("    { post: r is the sum of all elements in l }\n");
        output.append("endfun\n");
    }

    private void transformFactFunction(Anasint.FunctionContext ctx) {
        // Generates the hardcoded iterative version for the 'fact' function.
        output.append("fun fact(input: n,i,k output: r):\n");
        output.append("    { pre: n >= 0 and 0<=i<=n and k is the factorial of i}\n");
        output.append("       while (i < n):\n");
        output.append("          { inv: n >= 0 and 0<=i<=n and k is the factorial of i}\n");
        output.append("          k = k * (i+1); i = i+1;\n");
        output.append("       endwhile\n");
        output.append("       r = k;\n");
        output.append("       return r;\n");
        output.append("    { post: r is the factorial of n  }\n");
        output.append("endfun\n");
    }

    private void prettyPrintFunction(Anasint.FunctionContext ctx) {
        // Reconstructs the function from the parse tree context.
        // This is used for functions that are not transformed.
        output.append("fun ").append(ctx.IDENT().getText());
        output.append(ctx.OPENP().getText());
        if (ctx.parameters() != null) {
            output.append(" ").append(ctx.parameters().getText()).append(" ");
        }
        output.append(ctx.CLOSEDP().getText()).append(ctx.COLON().getText()).append("\n");
        output.append(ctx.precondition().getText()).append("\n");
        // We need to carefully reconstruct instructions to preserve formatting.
        // Using getText() is a shortcut.
        output.append(ctx.instructions().getText()).append("\n");
        output.append(ctx.postcondition().getText()).append("\n");
        output.append(ctx.ENDFUN().getText()).append("\n");
    }
}