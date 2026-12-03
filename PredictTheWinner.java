
public class PredictTheWinner {

    public static boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        Integer[][] memo = new Integer[n][n];
        return getLead(nums, 0, n - 1, memo) >= 0;
    }

    private static int getLead(int[] nums, int left, int right, Integer[][] memo) {
        // Base case: only one number left
        if (left == right) {
            return nums[left];
        }

        // Return already calculated result
        if (memo[left][right] != null) {
            return memo[left][right];
        }

        // Try both ends and pick the better outcome
        int pickLeft = nums[left] - getLead(nums, left + 1, right, memo);
        int pickRight = nums[right] - getLead(nums, left, right - 1, memo);

        memo[left][right] = Math.max(pickLeft, pickRight);
        return memo[left][right];
    }

    public static void main(String[] args) {
      
        int[] nums1 = {1, 5, 2};
        System.out.println("Output: " + predictTheWinner(nums1)); // false


    }
}