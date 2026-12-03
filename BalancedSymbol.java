
package tuto6;

import java.util.Stack;
import java.util.Scanner;

public class BalancedSymbol {

    public static void main(String[] args)
    {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an expression : ");
        String expression = scanner.nextLine();

        Stack<Character> stack = new Stack<>();

        boolean balanced = true;

        for (int i = 0; i < expression.length(); i++)
        {

            char symbol = expression.charAt(i);

            if (symbol == '(' || symbol == '{' || symbol == '[') 
            {

                stack.push(symbol);

            }

            else if (symbol == ')' || symbol == '}' || symbol == ']')
            {

                if (stack.isEmpty())
                {

                    balanced = false;
                    break;

                }

                char opening = stack.pop();

                
                if ((symbol == ')' && opening != '(') ||
                    (symbol == '}' && opening != '{') ||
                    (symbol == ']' && opening != '[')) {

                    balanced = false;
                    break;
                }
            }
        }

        System.out.print("\nThe Result : ");
        if (balanced && stack.isEmpty()) {

            System.out.println("Balanced");

        } else {

            System.out.println("Not Balanced");

        }

        scanner.close();
    }
}
