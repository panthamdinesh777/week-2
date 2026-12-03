
    
import java.util.Stack;

public class ParsingABoolean {

    public static boolean parseBoolExpr(String expression) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            // Skip commas and opening brackets
            if (ch == ',' || ch == '(') {
                continue;
            }

            // Push operators ('!', '&', '|') and booleans ('t', 'f') onto the stack
            if (ch != ')') {
                stack.push(ch);
            } else {
                // Pop all 't' and 'f' values inside the current closing bracket
                boolean hasTrue = false;
                boolean hasFalse = false;

                while (stack.peek() == 't' || stack.peek() == 'f') {
                    char val = stack.pop();
                    if (val == 't') {
                        hasTrue = true;
                    } else {
                        hasFalse = true;
                    }
                }

                // Pop the operator for this bracket and push the evaluated result
                char operator = stack.pop();
                char result = evaluate(operator, hasTrue, hasFalse);
                stack.push(result);
            }
        }

        // The single remaining character on the stack is the final answer
        return stack.pop() == 't';
    }

    private static char evaluate(char operator, boolean hasTrue, boolean hasFalse) {
        if (operator == '!') {
            return hasTrue ? 'f' : 't';   // NOT flips the single value
        } else if (operator == '&') {
            return hasFalse ? 'f' : 't';  // AND is false if at least one 'f' exists
        } else {
            return hasTrue ? 't' : 'f';   // OR is true if at least one 't' exists
        }
    }

    public static void main(String[] args) {
        String expression = "!(&(f,t))";
        System.out.println("Output: " + parseBoolExpr(expression)); // Output: true
    }
}