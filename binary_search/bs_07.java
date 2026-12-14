package binary_search;

public class bs_07 {
    public static int findMin(int[] nums) {
        int low = 0;
        int high = nums.length-1;
        while(low < high){
            int mid = low+(high-low)/2;
            if(nums[low] == nums[mid] && nums[mid] == nums[high]){
                low++;
                high--;
            }
            else if(nums[mid] <= nums[high]){
                high=mid;
            }
            else{
                low=mid+1;
            }
        }
        return nums[low];
    }
    public static void main(String[] args) {
        int[] nums = {2, 2, 2, 0, 1};
        System.out.print(findMin(nums));
    }
}
