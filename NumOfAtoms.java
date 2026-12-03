
import java.util.*;

public class NumOfAtoms {

    public static String countOfAtoms(String formula) {
        // Stack holds a TreeMap for each bracket level (TreeMap keeps atoms sorted A-Z)
        Stack<TreeMap<String, Integer>> stack = new Stack<>();
        stack.push(new TreeMap<>());

        int i = 0;
        int n = formula.length();

        while (i < n) {
            char ch = formula.charAt(i);

            if (ch == '(') {
                // Start a new map for the inside of the bracket
                stack.push(new TreeMap<>());
                i++;
            } 
            else if (ch == ')') {
                // Pop the inner bracket's atom counts
                TreeMap<String, Integer> innerMap = stack.pop();
                i++;

                // Read the multiplier right after ')' (default is 1)
                int start = i;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    i++;
                }
                int multiplier = (start < i) ? Integer.parseInt(formula.substring(start, i)) : 1;

                // Multiply inner counts and merge into the outer map
                TreeMap<String, Integer> outerMap = stack.peek();
                for (String atom : innerMap.keySet()) {
                    int total = outerMap.getOrDefault(atom, 0) + (innerMap.get(atom) * multiplier);
                    outerMap.put(atom, total);
                }
            } 
            else {
                // Step 1: Read atom name (1 uppercase + any lowercase letters)
                int start = i;
                i++;
                while (i < n && Character.isLowerCase(formula.charAt(i))) {
                    i++;
                }
                String atom = formula.substring(start, i);

                // Step 2: Read atom count (default is 1 if no number follows)
                start = i;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    i++;
                }
                int count = (start < i) ? Integer.parseInt(formula.substring(start, i)) : 1;

                // Step 3: Add to the current map on top of the stack
                TreeMap<String, Integer> currentMap = stack.peek();
                currentMap.put(atom, currentMap.getOrDefault(atom, 0) + count);
            }
        }

        // Build the final sorted string
        StringBuilder result = new StringBuilder();
        TreeMap<String, Integer> finalMap = stack.peek();
        for (String atom : finalMap.keySet()) {
            result.append(atom);
            int count = finalMap.get(atom);
            if (count > 1) {
                result.append(count);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String formula = "Mg(OH)2";
        System.out.println("Output: " + countOfAtoms(formula)); // Output: H2MgO2
    }
}