package binary_search;

public class bs_08 {
    public static int findPeakElement(int[] nums) {
        int low=0;
        int high=nums.length-1;
        while(low<high){
            int mid=low+(high-low)/2;
            if(nums[mid]<nums[mid+1]){
                low=mid+1;
            }else if(nums[mid]>nums[mid+1]){
                high=mid;
            }
        }
        return high;
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 3, 5, 6, 4};
        System.out.print(findPeakElement(nums));
    }
}
