
    
public class CountGoodNumbers {
    static long MOD = 1000000007;

    public static void main(String[] args) {
        // Example 2: n = 4 -> Expected Output: 400
        long n = 4;

        long evenPositions = (n + 1) / 2;
        long oddPositions = n / 2;

        long ans = (power(5, evenPositions) * power(4, oddPositions)) % MOD;
        System.out.println("Good Numbers: " + ans);
    }

    public static long power(long base, long exp) {
        long result = 1;
        while (exp > 0) {
            if (exp % 2 == 1) {
                result = (result * base) % MOD;
            }
            base = (base * base) % MOD;
            exp /= 2;
        }
        return result;
    }
}