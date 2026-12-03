package tuto6;

import java.util.Stack;
import java.util.Scanner;

public class ReversedString 
{

    public static void main(String[] args) 
    {

        Scanner scanner = new Scanner(System.in);

        Stack<Character> stack = new Stack<>();

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        for (int i = 0; i < input.length(); i++)
        {
            stack.push(input.charAt(i));
        }

        String reversed = "";

        while (!stack.isEmpty())
        {
            reversed += stack.pop();
        }

        System.out.println("\nReversed String: " + reversed);

        scanner.close();
    }
}
