
package tuto6;

import java.util.Stack;
import java.util.Scanner;

public class BalanceSymbolChecker
{

    public static void main(String[] args)
    {

        Scanner scanner = new Scanner(System.in);

        while (true) 
        {

            Stack<Character> stack = new Stack<>();

            System.out.print("\nEnter an expression (or type 'exit' to stop): ");
            String expression = scanner.nextLine().trim();

            
            if (expression.equalsIgnoreCase("exit"))
            {
                System.out.println("\nProgram terminated. Thank you!");
                break;
            }

            
            if (!expression.endsWith(";")) 
            {
                System.out.println("\nERROR: no END OF STRING in the expression");
                continue;
            }

            boolean balanced = true;

            
            for (int i = 0; i < expression.length() - 1; i++) 
            {

                char symbol = expression.charAt(i);

                
                if (symbol == '(' || symbol == '[') 
                {

                    stack.push(symbol);

                }

                
                else if (symbol == ')' || symbol == ']') 
                {

                    
                    if (stack.isEmpty()) 
                    {

                        balanced = false;
                        break;

                    }

                    char opening = stack.pop();

                    
                    if ((symbol == ')' && opening != '(') ||
                        (symbol == ']' && opening != '['))
                    {

                        balanced = false;
                        break;

                    }
                }
            }

            
            if (balanced && stack.isEmpty())
            {

                System.out.println("\nBalance");

            }

            else 
            {

                System.out.println("\nUnbalance");

            }
        }

        scanner.close();
    }
}
