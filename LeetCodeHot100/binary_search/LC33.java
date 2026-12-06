package LeetCodeHot100.binary_search;

public class LC33 {
    // 每次mid会把数组分成两部分，一部分有序，一部分有断点，分类讨论
    public int search(int[] nums, int target) {
        int left=0,right=nums.length-1;
        int mid = 0;
        while(left<=right){
            mid = (left+right)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]>=nums[0]){
                //左边有序
                if(nums[mid]<target){
                    left=mid+1;
                }else if(target>=nums[0]){
                    right=mid-1;
                }else{
                    left = mid+1;
                }
            }else{
                //右边有序
                if(nums[mid]>target){
                    right = mid-1;
                }else if(target>=nums[0]){
                    right=mid-1;
                }else{
                    left=mid+1;
                }
            }
        }
        return -1;
    }
}
