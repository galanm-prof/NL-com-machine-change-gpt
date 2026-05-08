import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class Main2 {
    static FileWriter file;  //Fichero de salida

    private static void open_file(String f){
        try{
            file = new FileWriter(f.substring(0,f.length()-4)+".il");
        }catch(IOException e) {}
    }

    private static void close_file(){
        try{
            file.close();
        }catch(IOException e) {}
    }

    private static void write_file(String code){
        try{
            file.write(code);
        }catch(IOException e) {}
    }
    public static void main(String[] args) throws Exception{
        CharStream input = CharStreams.fromFileName(args[0]);
        //Analex lexer = new Analex(input);
        Analex lexer = new Analex(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        //Anasint parser = new Anasint(tokens);
        Anasint parser = new Anasint(tokens);
        //ParseTree tree = parser.programa();

        //---------------------------------------------------
        //Mostrar el �rbol de an�lisis
        ParseTree tree = parser.program();
        //JFrame frame = new JFrame("�rbol de An�lisis");
        JFrame frame = new JFrame("PARSE TREE");

        TreeViewer viewr = new TreeViewer(Arrays.asList(
                parser.getRuleNames()),tree);
        viewr.setScale(1.3);//scale a little
        JScrollPane panel = new JScrollPane(viewr);

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600,500);
        frame.setVisible(true);
        //-----------------------------------------------------
        //int errores_sint�cticos=parser.getNumberOfSyntaxErrors();

        if (parser.getNumberOfSyntaxErrors()==0){
            Compiler2 compiler = new Compiler2();

            compiler.visit(tree);
            String code=compiler.getCompiledCode();
            open_file(args[0]);
            write_file(code);
            close_file();

            System.out.println(code);
        }
        else
           System.out.println("No compilation due to sintax errors.");
    }
}
