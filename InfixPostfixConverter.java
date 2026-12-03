
package tuto6;

import java.util.Stack;
import java.util.Scanner;

public class InfixPostfixConverter {

    // Check operator precedence
    public static int precedence(char operator) {

        if (operator == '+' || operator == '-') {
            return 1;
        }

        if (operator == '*' || operator == '/') {
            return 2;
        }

        return 0;
    }

    // Convert infix to postfix
    public static String convertToPostfix(String expression) {

        Stack<Character> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();

        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {

            // If token is a number, add to output
            if (token.matches("\\d+")) {

                postfix.append(token).append(" ");

            }

            // If opening parenthesis, push into Stack
            else if (token.equals("(")) {

                stack.push('(');

            }

            // If closing parenthesis
            else if (token.equals(")")) {

                while (!stack.isEmpty() && stack.peek() != '(') {

                    postfix.append(stack.pop()).append(" ");

                }

                if (stack.isEmpty()) {
                    return "ERROR: Mismatched parentheses";
                }

                stack.pop();
            }

            // If operator
            else if (token.length() == 1 &&
                    "+-*/".contains(token)) {

                char operator = token.charAt(0);

                while (!stack.isEmpty() &&
                        stack.peek() != '(' &&
                        precedence(stack.peek()) >= precedence(operator)) {

                    postfix.append(stack.pop()).append(" ");

                }

                stack.push(operator);

            }

            else {
                return "ERROR: Invalid expression";
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {

            if (stack.peek() == '(') {
                return "ERROR: Mismatched parentheses";
            }

            postfix.append(stack.pop()).append(" ");
        }

        return postfix.toString().trim();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.print("\nEnter mathematical expression (or type EXIT to stop): ");

            String expression = scanner.nextLine();

            if (expression.equalsIgnoreCase("EXIT")) {
                System.out.println("\nProgram terminated. Thank you!");
                break;
            }

            String result = convertToPostfix(expression);

            System.out.println("\nCalculation Result : " + result);
        }

        scanner.close();
    }
}
