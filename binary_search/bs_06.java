package binary_search;

public class bs_06 {
    public static int search(int[] nums, int k){
        int low = 0;
        int high = nums.length-1;
        while(low <= high){
            int mid = low+(high-low)/2;
            if(nums[mid] == k){
                return mid;
            }
            else if(nums[low] <= nums[mid]){
                if(nums[low] <= k && nums[mid] >= k){
                    high=mid-1;
                }else{
                    low=mid+1;
                }
            }else{
                if(nums[mid] <= k && nums[high] >= k){
                    low=mid+1;
                }else{
                    high=mid-1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        System.out.print(search(nums, target));
    }
}
