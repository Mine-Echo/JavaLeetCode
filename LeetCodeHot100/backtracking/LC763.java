package LeetCodeHot100.backtracking;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LC763 {
    class Solution {
        public List<Integer> partitionLabels(String s) {
            Map<Character, Integer> mp = new HashMap<>();
            for(int i=0;i<s.length();i++){
                mp.put(s.charAt(i), i);
            }
            List<Integer> result = new ArrayList<>();
            for(int i=0;i<s.length();i++){
                int left = i, right = mp.get(s.charAt(i));
                while(i<right){
                    right = Math.max(mp.get(s.charAt(++i)), right);
                }
                result.add(right-left+1);

            }
            return result;
        }
    }
}
