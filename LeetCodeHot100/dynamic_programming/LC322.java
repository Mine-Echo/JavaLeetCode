package LeetCodeHot100.dynamic_programming;

import java.util.Arrays;

public class LC322 {
    public int coinChange(int[] coins, int amount) {
        int[] nums = new int[amount + 1];
        Arrays.fill(nums, Integer.MAX_VALUE);
        nums[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int j = 0; j < coins.length; j++) {
                if (coins[j] <= i && nums[i - coins[j]] != Integer.MAX_VALUE) {
                    nums[i] = Math.min(nums[i], nums[i - coins[j]] + 1);
                }
            }
        }
        return nums[amount] == Integer.MAX_VALUE ? -1 : nums[amount];
    }
}
