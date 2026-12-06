package LeetCodeHot100.stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class LC739 {

    // class Solution {
    //     public int[] dailyTemperatures(int[] temperatures) {
    //         int [] result = new int[temperatures.length];
    //         int [] index = new int[101];
    //         Arrays.fill(index, Integer.MAX_VALUE);
    //         for(int i=temperatures.length-1;i>=0;i--){
    //             index[temperatures[i]] = i;
    //             int min = Integer.MAX_VALUE;
    //             for(int j = temperatures[i]+1;j<=100;j++){
    //                 if(index[j]<min){
    //                     min = index[j];
    //                 }
    //             }
    //             result[i] = min==Integer.MAX_VALUE?0:min-i;
    //         }
    //         return result;
    //     }
    // }


    class Solution {
        public int[] dailyTemperatures(int[] temperatures) {
            Deque<Integer> index = new ArrayDeque<>();//递减栈
            int[] result = new int[temperatures.length];
            for(int i =0;i<temperatures.length;i++){
                while(!index.isEmpty()&&temperatures[index.peek()]<temperatures[i]){
                    int j = index.pop();
                    result[j] = i-j;
                }
                index.push(i);
            }
            while(!index.isEmpty()){
                int i = index.pop();
                result[i]=0;
            }
            return result;
        }
    }
}
