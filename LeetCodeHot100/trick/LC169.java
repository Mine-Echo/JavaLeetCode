package LeetCodeHot100.trick;

public class LC169 {
    public int majorityElement(int[] nums) {
        int number = Integer.MAX_VALUE, n = 0;
        for (int num : nums) {
            if (number == num) {
                n++;
            } else if (n == 0) {
                number = num;
                n = 1;
            } else {
                n--;
            }
        }
        return number;
    }
}
