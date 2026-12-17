package LeetCodeHot100.dynamic_programming;

public class LC152 {
    class Solution {
        //这个思路太变态了
        //从左到右和从右到左分别计算乘积，取最大值
        public int maxProduct(int[] nums) {
            int left = nums[0] != 0 ? nums[0] : 1;
            int right = nums[nums.length - 1] != 0 ? nums[nums.length - 1] : 1;
            int result = Math.max(nums[0], nums[nums.length - 1]);
            for (int i = 1; i < nums.length; i++) {
                left *= nums[i];
                right *= nums[nums.length - i - 1];
                result = Math.max(result, Math.max(left, right));
                if (nums[i] == 0) left = 1;
                if (nums[nums.length - 1 - i] == 0) right = 1;
            }
            return result;
        }

        // 动态规划
        // public int maxProduct(int[] nums) {
        //     int n = nums.length;
        //     int[] maxNum = new int[n];
        //     int[] minNum = new int[n];
        //     maxNum[0] = minNum[0] = nums[0];
        //     int res = nums[0];
        //     for (int i = 1; i < n; i++) {
        //         maxNum[i] = Math.max(nums[i], Math.max(maxNum[i - 1] * nums[i], minNum[i - 1] * nums[i]));
        //         minNum[i] = Math.min(nums[i], Math.min(maxNum[i - 1] * nums[i], minNum[i - 1] * nums[i]));
        //         res = Math.max(res, maxNum[i]);
        //     }
        //     return res;
        // }
    }


}
