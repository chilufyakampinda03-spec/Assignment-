import java.util.*;

public class InfixToPostfix {
    
    private static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '^';
    }
    
    private static int getPrecedence(char ch) {
        switch(ch) {
            case '^': return 3;
            case '*': 
            case '/': return 2;
            case '+': 
            case '-': return 1;
            default: return 0;
        }
    }
    
    private static boolean isOperand(char ch) {
        return Character.isLetterOrDigit(ch);
    }
    
    public static String infixToPostfix(String infix) {
        Stack<Character> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();
        
        for (int i = 0; i < infix.length(); i++) {
            char ch = infix.charAt(i);
            
            if (isOperand(ch)) {
                postfix.append(ch);
            }
            else if (ch == '(') {
                stack.push(ch);
            }
            else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(stack.pop());
                }
                if (!stack.isEmpty() && stack.peek() == '(') {
                    stack.pop();
                }
            }
            else if (isOperator(ch)) {
                while (!stack.isEmpty() && stack.peek() != '(' && 
                       getPrecedence(stack.peek()) >= getPrecedence(ch)) {
                    if (ch == '^' && getPrecedence(stack.peek()) > getPrecedence(ch)) {
                        break;
                    }
                    postfix.append(stack.pop());
                }
                stack.push(ch);
            }
        }
        
        while (!stack.isEmpty()) {
            postfix.append(stack.pop());
        }
        
        return postfix.toString();
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Infix to Postfix Converter ===");
        System.out.println("Enter infix expression (e.g., A+B*C): ");
        String infix = scanner.nextLine();
        
        infix = infix.replaceAll("\\s+", "");
        
        String postfix = infixToPostfix(infix);
        
        System.out.println("\nInfix Expression: " + infix);
        System.out.println("Postfix Expression: " + postfix);
        
        scanner.close();
    }
}
