  

public class MaximumBitwiseOR {

    public static int countMaxOrSubsets(int[] nums) {
        // Step 1: Maximum OR is the bitwise OR of the whole array
        int maxOr = 0;
        for (int num : nums) {
            maxOr = maxOr | num;
        }

        // Step 2: Count subsets whose bitwise OR equals maxOr
        return countSubsets(nums, 0, 0, maxOr);
    }

    private static int countSubsets(int[] nums, int index, int currentOr, int maxOr) {
        // Base case: all elements have been decided
        if (index == nums.length) {
            return (currentOr == maxOr) ? 1 : 0;
        }

        // Choice 1: Include current number
        int include = countSubsets(nums, index + 1, currentOr | nums[index], maxOr);

        // Choice 2: Exclude current number
        int exclude = countSubsets(nums, index + 1, currentOr, maxOr);

        return include + exclude;
    }

    public static void main(String[] args) {
        int[] nums = {3, 1};
        System.out.println("Output: " + countMaxOrSubsets(nums)); // Output: 2
    }
}