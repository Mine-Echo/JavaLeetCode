package LeetCodeHot100.stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class LC394 {
    class Solution {
        public String decodeString(String s) {
            Deque<String> st = new ArrayDeque<>();
            for(char ch: s.toCharArray()){
                if(ch == ']'){
                    StringBuilder tmp= new StringBuilder();
                    while(!"[".equals(st.peek())){
                        tmp.append(st.pop());
                    }
                    st.pop();
                    //处理数字
                    StringBuilder num = new StringBuilder();
                    while(!st.isEmpty() && Character.isDigit(st.peek().charAt(0))){
                        num.append(st.pop());
                    }
                    num.reverse();

                    StringBuilder str = new StringBuilder();
                    for(int i=0;i<Integer.parseInt(num.toString());i++){
                        str.append(tmp);
                    }
                    st.push(str.toString());
                }else{
                    st.push(String.valueOf(ch));
                }
            }
            StringBuilder result = new StringBuilder();
            while(!st.isEmpty()){
                result.append(st.pop());
            }
            result.reverse();
            return result.toString();
        }
    }
}
