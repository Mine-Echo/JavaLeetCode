package LeetCodeHot100.binary_search;

public class LC153 {
    public int findMin(int[] nums) {
        int left=0,right = nums.length-1;
        int mid=0;
        if(nums[0]<=nums[nums.length-1]){
            return nums[0];
        }
        while(left<=right){
            mid=(left+right)/2;
            if((mid==0||nums[mid]<nums[mid-1])&&(mid == nums.length-1||nums[mid]<nums[mid+1])){ //找到
                return nums[mid];
            }
            //左边有序
            if(nums[mid]>=nums[0]&&nums[mid]>=nums[nums.length-1]){
                left=mid+1;
            }else{//右边有序
                right = mid-1;
            }
        }
        return -1;
    }
}