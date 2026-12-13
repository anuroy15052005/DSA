package binary_search;

public class bs_02 {
    public int[] searchRange(int[] nums, int target) {
        int[] ans = {-1, -1};

        for(int i = 0; i < 2; i++){
            int low = 0;
            int high = nums.length-1;
            while(low <= high){
                int mid = low+(high-low)/2;
                if(nums[mid] == target){
                    ans[i] = mid;
                    if(i == 0){
                        high = mid-1;
                    }else{
                        low = mid+1;
                    }
                }else if(nums[mid] < target){
                    low = mid+1;
                }else{
                    high = mid-1;
                }
            }
        }
        return ans;
    }
}
