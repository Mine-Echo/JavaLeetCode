package LeetCodeHot100.dynamic_programming;

public class LC300 {
    // class Solution {
    //     // 动态规划
    //     public int lengthOfLIS(int[] nums) {
    //         int[] dp = new int[nums.length];
    //         java.util.Arrays.fill(dp, 1); // 长度
    //         int m = 1;
    //         for (int i = 1; i < nums.length; i++) {
    //             for (int j = 0; j < i; j++) {
    //                 if (nums[i] > nums[j]) {
    //                     dp[i] = Math.max(dp[i], dp[j] + 1);
    //                 }
    //             }
    //             m = Math.max(m, dp[i]);
    //         }
    //         return m;
    //     }
    // }

    // 动态规划+二分查找
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        java.util.Arrays.fill(dp, Integer.MAX_VALUE); // 长度为i+1的序列的尾部元素
        dp[0] = nums[0];
        int res = 0;
        for (int it = 1; it < nums.length; it++) {
            int i = 0, j = res;
            while (i <= j) {
                int mid = (i + j) / 2;
                if (dp[mid] < nums[it]) {
                    i = mid + 1;
                } else {
                    j = mid - 1;
                }
            }
            dp[i] = Math.min(nums[it], dp[i]);
            res = Math.max(i, res);
        }
        return res + 1;
    }
}
