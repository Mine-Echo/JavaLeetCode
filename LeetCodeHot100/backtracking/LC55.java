package LeetCodeHot100.backtracking;

public class LC55 {
    class Solution {
        public boolean canJump(int[] nums) {
            int i = nums.length-1;
            while(true){
                boolean can = false;
                for(int j = i-1;j>=0;j--){
                    if(nums[j]+j>=i){ //能跳到
                        i = j;
                        can = true;
                        break;
                    }
                }
                if(i==0){
                    return true;
                }
                if(!can){
                    return false;
                }
            }
        }
    }
}
