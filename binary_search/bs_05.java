package binary_search;

public class bs_05 {
    public static int findMin(int[] nums) {
        int low = 0;
        int high = nums.length-1;
        while(low < high){
            int mid = low+(high-low)/2;
            if(nums[mid] > nums[high]){
                low = mid+1;
            }else{
                high = mid;
            }
        }
        return nums[low];
    }
    public static void main(String[] args) {
        int[] nums = {6, 7, 8, 9, 10, 1, 2, 3, 4, 5};
        System.out.print(findMin(nums));
    }
}
