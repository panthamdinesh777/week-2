
public class KthSymbol {
    public static void main(String[] args) {
        // Example: n = 3, k = 3 (Row 3 is "0110" -> 3rd symbol is 1)
        int n = 3;
        int k = 3;

        int flips = 0;
        while (n > 1) {
            if (k % 2 == 0) {
                flips++;
            }
            k = (k + 1) / 2;
            n--;
        }

        int ans = (flips % 2 == 0) ? 0 : 1;
        System.out.println("Symbol: " + ans);
    }
}