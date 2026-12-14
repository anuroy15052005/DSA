package binary_search;

public class bs_04 {
    public static int[] searchRange(int[] nums, int target) {
        int[] ans = {-1, -1};
        int low = 0;
        int high = nums.length-1;
        while(low <= high){
            int mid = low+(high-low)/2;
            if(nums[mid] == target){
                ans[0] = mid;
                high = mid-1;
            }else if(nums[mid] < target){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        low = 0;
        high = nums.length-1;
        while(low <= high){
            int mid = low+(high-low)/2;
            if(nums[mid] == target){
                ans[1] = mid;
                low = mid+1;
            }else if(nums[mid] < target){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;
        int[] ans = searchRange(nums, target);
        for(int x: ans){
            System.out.print(x+" ");
        }
    }
}
