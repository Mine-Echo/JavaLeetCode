package LeetCodeHot100.binary_search;

public class LC34 {
    public int[] searchRange(int[] nums, int target) {
        int[] result={-1,-1};
        int left = 0, right = nums.length-1;
        int mid=0;
        while(left<=right){
            mid = (left+right)/2;
            if(nums[mid] == target){
                break;
            }else if(nums[mid]<target){
                left = mid+1;
            }else{
                right = mid-1;
            }
        }
        if(left>right) return result;
        int l,r,m;
        //找左边
        l=left;
        r=mid;
        while(l<=r){
            m = (l+r)/2;
            if(nums[m]==target){
                if(m==0||nums[m-1]!=target){
                    result[0] = m;
                    break;
                }else{
                    r=m-1;
                }
            }else{
                l=m+1;
            }
        }

        //找右边
        l=mid;
        r=right;
        while(l<=r){
            m = (l+r)/2;
            if(nums[m]==target){
                if((m==nums.length-1)||nums[m+1]!=target){
                    result[1] = m;
                    break;
                }else{
                    l=m+1;;
                }
            }else{
                r=m-1;
            }
        }
        return result;
    }
}
