package LeetCodeHot100.trick;

public class LC287 {
    class Solution {
        public int findDuplicate(int[] nums) {
            int slow = 0, fast = 0;
            while (true) {
                slow = nums[slow];
                fast = nums[nums[fast]];
                if (slow == fast) {
                    break;
                }
            }
            int ptr = 0;
            while (ptr != slow) {
                ptr = nums[ptr];
                slow = nums[slow];
            }
            return slow;
        }
    }
}
