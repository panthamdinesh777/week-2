

public class SumOfPowerof3 {

    public static boolean checkPowersOfThree(int n) {
        while (n > 0) {
            int remainder = n % 3;
            if (remainder == 2) {
                return false; // A power of 3 cannot be used twice
            }
            n = n / 3;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(  checkPowersOfThree(12)); // true
      
    }
}