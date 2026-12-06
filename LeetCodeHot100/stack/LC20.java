package LeetCodeHot100.stack;

import java.util.ArrayList;
import java.util.List;

public class LC20 {
    public boolean isValid(String s) {
        List<Character> stack = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='('||ch=='{'||ch=='['){
                stack.add(ch);
            }else{
                if(stack.isEmpty()) return false;
                char back = stack.get(stack.size()-1);
                if((ch==')'&&back=='(')
                    ||(ch=='}'&&back=='{')
                    ||(ch==']'&&back=='[')){
                        stack.remove(stack.size()-1);
                }
                else
                    return false;
            }
        }
        if(stack.size()==0){
            return true;
        }
        return false;
    }
}
