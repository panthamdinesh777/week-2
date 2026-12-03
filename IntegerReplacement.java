    

public class IntegerReplacement {
    public static void main(String[] args) {
        // Example 2: n = 7 -> Expected Output: 4
        long n = 7;
        int steps = 0;

        while (n > 1) {
            if (n % 2 == 0) {
                n /= 2;
            } else if (n == 3 || n % 4 == 1) {
                n--;
            } else {
                n++;
            }
            steps++;
        }

        System.out.println("Minimum operations: " + steps);
    }
}