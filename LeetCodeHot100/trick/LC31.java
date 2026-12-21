package LeetCodeHot100.trick;

public class LC31 {
    public void nextPermutation(int[] nums) {
        if (nums.length == 1) return;
        int front = nums.length - 2;
        while (front >= 0 && nums[front] >= nums[front + 1]) {
            --front;
        }
        if (front >= 0) {
            int back = nums.length - 1;
            while (nums[back] <= nums[front]) {
                --back;
            }
            // swap
            int temp = nums[front];
            nums[front] = nums[back];
            nums[back] = temp;
        }
        // reverse nums[front+1 .. end]
        int left = front + 1;
        int right = nums.length - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}
