public class PowerOf4 {
    public static void main(String[] args) {
        int n = 16; // Example 1 -> Output: true

        while (n > 1 && n % 4 == 0) {
            n /= 4;
        }

        System.out.println(n == 1);
    }
}