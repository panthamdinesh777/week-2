

import java.util.ArrayList;
import java.util.List;

public class AddParanthesis {
    public static void main(String[] args) {
        // Example 2: expression = "2*3-4*5" -> Expected Output: [-34, -14, -10, -10, 10]
        String expression = "2*3-4*5";
        List<Integer> result = diffWaysToCompute(expression);
        System.out.println("Results: " + result);
    }

    public static List<Integer> diffWaysToCompute(String expression) {
        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            if (c == '+' || c == '-' || c == '*') {
                List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                List<Integer> right = diffWaysToCompute(expression.substring(i + 1));

                for (int a : left) {
                    for (int b : right) {
                        if (c == '+') res.add(a + b);
                        else if (c == '-') res.add(a - b);
                        else if (c == '*') res.add(a * b);
                    }
                }
            }
        }

        if (res.isEmpty()) {
            res.add(Integer.parseInt(expression));
        }

        return res;
    }
}