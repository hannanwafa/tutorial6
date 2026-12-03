
package tuto6;

import java.util.Stack;
import java.util.Scanner;

class UndoEditor
{
    Stack<String> textStack = new Stack<>();
    Stack<String> undoStack = new Stack<>();
    
    public void addText(String word) 
    {
        textStack.push(word);
    }

    public String undo()
    {

        if (textStack.isEmpty()) 
        {
            return "Nothing to undo.";
        }

        String word = textStack.pop();
        undoStack.push(word);

        return word;
    }

    public void displayResult()
    {

        System.out.println("\nFinal Sentence:");

        if (textStack.isEmpty()) {
            System.out.println("(Empty)");
        } 
        else
        {
            for (String word : textStack) 
            {
                System.out.print(word + " ");
            }
            System.out.println();
        }

        System.out.println("\nUndo History:");

        if (undoStack.isEmpty()) 
        {
            System.out.println("(Empty)");
        } 
        else
        {
            for (String word : undoStack) 
            {
                System.out.print(word + " ");
            }
            System.out.println();
        }
    }
}

public class MyUndoEditor 
{

    public static void main(String[] args) 
    {

        Scanner scanner = new Scanner(System.in);

        UndoEditor editor = new UndoEditor();

        while (true) 
        {

            System.out.print("\nEnter a word (type UNDO to undo or EXIT to finish and display results): ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("EXIT")) 
            {
                editor.displayResult();
                break;
            }

            else if (input.equalsIgnoreCase("UNDO")) 
            {

                String result = editor.undo();
                System.out.println(result);

            }

            else {
                editor.addText(input);
            }
        }

        scanner.close();
    }
}
