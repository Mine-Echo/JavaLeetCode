package LeetCodeHot100.dynamic_programming;

import java.util.ArrayList;
import java.util.List;

public class LC70 {
    class Solution {
        public int climbStairs(int n) {
            //f(n) = f(n-1) + f(n-2)
            List<Integer> dp= new ArrayList<>(n+1);
            if(n==1||n==2) return n;
            dp.add(0);//dummy
            dp.add(1);
            dp.add(2);
            int index = 3;
            while(index<=n){
                dp.add(dp.get(index-1)+dp.get(index-2));
                ++index;
            }
            return dp.get(n);
        }
    }
}