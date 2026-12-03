
package tuto6;

import java.util.Stack;
import java.util.Scanner;

public class BalancedHTMLTags
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        while (true)
        {

            Stack<String> stack = new Stack<>();

            System.out.print("\nEnter HTML text (or type 'exit' to stop): ");
            String expression = scanner.nextLine();

            if (expression.equalsIgnoreCase("exit")) 
            {
                System.out.println("Program terminated. Thank you!");
                break;
            }

            boolean balanced = true;

            for (int i = 0; i < expression.length(); i++) 
            {

                if (expression.charAt(i) == '<') 
                {

                    int end = expression.indexOf('>', i);

                    if (end == -1)
                    {
                        balanced = false;
                        break;
                    }

                    String tag = expression.substring(i, end + 1);

                    if (tag.equals("<p>") ||
                        tag.equals("<b>") ||
                        tag.equals("<i>") ||
                        tag.equals("<u>")) {

                        
                        stack.push(tag);

                    } 
                    
                    else if (tag.equals("</p>") ||
                               tag.equals("</b>") ||
                               tag.equals("</i>") ||
                               tag.equals("</u>")) 
                    {

                        
                        if (stack.isEmpty())
                        {
                            balanced = false;
                            break;
                        }

                        String openingTag = stack.pop();

                        if (!tag.equals("</" +
                            openingTag.substring(1)))
                        {

                            balanced = false;
                            break;
                        }
                    }

                    i = end;
                }
            }

            
            if (balanced && stack.isEmpty())
            {
                System.out.println("Balance");
            } 
            else 
            {
                System.out.println("Not balance");
            }
        }

        scanner.close();
    }
}
