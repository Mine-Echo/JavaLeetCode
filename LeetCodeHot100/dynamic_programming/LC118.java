package LeetCodeHot100.dynamic_programming;

import java.util.ArrayList;
import java.util.List;

public class LC118 {
    class Solution {
        public List<List<Integer>> generate(int numRows) {
            // f(i, j) = f(i-1, j-1) + f(i-1, j);
            List<List<Integer>> result = new ArrayList<>();
            List<Integer> first =new ArrayList<>();
            first.add(1);
            result.add(first);
            for(int i=1;i<numRows;i++){
                List<Integer> res = new ArrayList<>();
                res.add(1);
                for(int j=1;j<i;j++){
                    res.add(result.get(i-1).get(j-1) + result.get(i-1).get(j));
                }
                res.add(1);
                result.add(res);
            }
            return result;
        }
    }
}
