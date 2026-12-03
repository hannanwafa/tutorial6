
package tuto6;

import java.util.Stack;
import java.util.Scanner;

public class PostFixMachine 
{

    public static void main(String[] args) 
    {

        Scanner scanner = new Scanner(System.in);

        while (true)
        {

            Stack<Integer> stack = new Stack<>();

            System.out.print("\nEnter a mathematical expression (or type 'exit' to stop): ");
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

            try
            {
                String[] tokens = expression.substring(0, expression.length() - 1).trim().split("\\s+");

                for (String token : tokens)
                {

                    if (token.matches("\\d{1,3}")) 
                    {

                        stack.push(Integer.parseInt(token));

                    }

                    else if (token.equals("+") || token.equals("-") ||
                             token.equals("*") || token.equals("/"))
                    {

                        if (stack.size() < 2) {
                            throw new IllegalArgumentException();
                        }

                        int operand2 = stack.pop();
                        int operand1 = stack.pop();

                        int result = 0;

                        switch (token) {

                            case "+":
                                result = operand1 + operand2;
                                break;

                            case "-":
                                result = operand1 - operand2;
                                break;

                            case "*":
                                result = operand1 * operand2;
                                break;

                            case "/":
                                if (operand2 == 0) {
                                    throw new ArithmeticException();
                                }
                                result = operand1 / operand2;
                                break;
                        }

                        stack.push(result);

                    }

                    else {
                        throw new IllegalArgumentException();
                    }
                }

                
                if (stack.size() == 1) 
                {
                    System.out.println("\nCalculation Result: " + stack.pop());
                }
                else 
                {
                    System.out.println("ERROR: Invalid mathematical expression");
                }

            }

            catch (ArithmeticException e)
            {
                System.out.println("ERROR: Division by zero");
            }

            catch (IllegalArgumentException e) 
            {
                System.out.println("ERROR: Invalid mathematical expression");
            }
        }

        scanner.close();
    }
}
