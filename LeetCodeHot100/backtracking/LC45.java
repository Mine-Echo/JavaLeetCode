package LeetCodeHot100.backtracking;

public class LC45 {
    class Solution {
        //贪心算法（我自己写的，O(n^2)）
        // public int jump(int[] nums) {
        //     int index = nums.length-1;
        //     int cnt=0;
        //     while(true){
        //         for(int i=0;i<index;i++){
        //             if(nums[i]+i>=index){
        //                 index = i;
        //                 cnt++;
        //                 break;
        //             }
        //         }
        //         if(index == 0){
        //             break;
        //         }
        //     }
        //     return cnt;
        // }

        //贪心算法（官方题解，O(n)），一段区间一段区间走
        public int jump(int[] nums) {
            int cnt=0;
            int max_position=0;
            int last = 0;
            for(int i=0;i<nums.length-1;i++){
                max_position = Math.max(max_position, nums[i]+i);
                if(i >= last){
                    last = max_position;
                    ++cnt;
                }
            }
            return cnt;
        }
    }
}
