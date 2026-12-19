package LeetCodeHot100.trick;

public class LC75 {
    class Solution {
        public void sortColors(int[] nums) {
            int left = 0, right = nums.length - 1;
            while (left <= right) {
                if (nums[left] == 0) {
                    left++;
                } else if (nums[right] != 0) {
                    right--;
                } else {
                    swap(nums, left, right);
                }
            }
            right = nums.length - 1;
            while (left <= right) {
                if (nums[left] == 1) {
                    left++;
                } else if (nums[right] == 2) {
                    right--;
                } else {
                    swap(nums, left, right);
                }
            }
        }

        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }
}
