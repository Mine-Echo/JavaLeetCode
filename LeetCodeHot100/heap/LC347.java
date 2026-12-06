package LeetCodeHot100.heap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LC347 {
    class Solution {
        class Node{
            int fre;
            int num;
            Node(int num, int fre){
                this.fre = fre;
                this.num = num;
            }
        }

        private void swap(List<Node> arr, int i, int j) {
            Node tmp = arr.get(i);
            arr.set(i, arr.get(j));
            arr.set(j, tmp);
        }

        private void desend(List<Node> arr, int i){
            for(int j = i;2*j+1<arr.size();){
                int left = 2*j+1, right = 2*j+2;
                if(right>=arr.size()){ //只有左节点
                    if(arr.get(left).fre>arr.get(j).fre){
                        swap(arr, left, j);
                    }
                    break;
                }
                //两个节点都在
                if(arr.get(j).fre>=arr.get(left).fre&&arr.get(j).fre>=arr.get(right).fre){
                    break;
                }else if(arr.get(left).fre>=arr.get(right).fre&&arr.get(left).fre>arr.get(j).fre){
                    swap(arr, left, j);
                    j = left;
                }else{
                    swap(arr, right, j);
                    j = right;
                }
            }
        }

        private void heaprify(List<Node> arr){
            if(arr.size()==1) return ;
            for(int i = (arr.size()-1)/2;i>=0;i--){
                //arr.get(i) 往下渗透
                desend(arr,i);
            }
        }

        public int[] topKFrequent(int[] nums, int k) {
            //准备 arr
            int fre=0,num=0;
            List<Node> arr = new ArrayList<>();
            Map<Integer, Integer> map= new HashMap<>();
            for(int i=0;i<nums.length;i++){
                if(map.containsKey(nums[i])){
                    map.put(nums[i], map.get(nums[i])+1);
                }else{
                    map.put(nums[i],1);
                }
            }
            for(Map.Entry<Integer, Integer> entry:map.entrySet()){
                arr.add(new Node(entry.getKey(),entry.getValue()));
            }

            heaprify(arr);
            int[] result = new int[k];
            for(int i=0;i<k;i++){
                result[i] = arr.get(0).num;
                arr.set(0, arr.get(arr.size() - 1));
                arr.remove(arr.size() - 1);
                desend(arr,0);
            }
            return result;
        }
    }
}
