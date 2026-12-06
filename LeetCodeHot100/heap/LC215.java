package LeetCodeHot100.heap;

public class LC215 {
    class Solution {

        private void swap(int[] arr, int i, int j) {
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }

        private void desend(int[] nums, int i, int len){
            for(int j = i;2*j+1<len;){
                int left = 2*j+1, right = 2*j+2;
                if(right>=len){ //只有左节点
                    if(nums[left]>nums[j]){
                        swap(nums, left, j);
                    }
                    break;
                }
                //两个节点都在
                if(nums[j]>=nums[left]&&nums[j]>=nums[right]){
                    break;
                }else if(nums[left]>=nums[right]&&nums[left]>nums[j]){
                    swap(nums, left, j);
                    j = left;
                }else{
                    swap(nums, right, j);
                    j = right;
                }
            }
        }

        private void heaprify(int[] nums, int len){
            if(len==1) return ;
            for(int i = (len-1)/2;i>=0;i--){
                //nums[i] 往下渗透
                desend(nums,i,len);
            }
        }

        public int findKthLargest(int[] nums, int k) {
            heaprify(nums, nums.length);
            int len = nums.length;
            for(int i=0;i<k-1;i++){
                nums[0] = nums[len-1];
                len--;
                desend(nums, 0, len);
            }

            return nums[0];
        }
    }
}
