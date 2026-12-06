package LeetCodeHot100.backtracking;

import java.util.ArrayList;
import java.util.List;

class LC131 {
    public List<List<String>> partition(String s) {
        List<String> res = new ArrayList<>();
        List<List<String>> result = new ArrayList<>();
        dfs(0,0,res,s,result);
        return result;
    }

    private boolean is_palindrome(String s, int left, int right){
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    private void dfs(int left, int index, List<String> res, String s, List<List<String>> result){
        if(index == s.length()){
            result.add(new ArrayList<String>(res));
            return ;
        }
        //不分割
        if(index<s.length()-1){
            dfs(left,index+1,res,s,result);
        }
        //分割
        if(is_palindrome(s,left,index)){
            res.add(s.substring(left, index+1));
            dfs(index+1,index+1,res,s,result);
            res.removeLast();
        }
    }
}