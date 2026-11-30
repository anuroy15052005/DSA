package TWO_D_DP;

import java.util.Scanner;

class dp_09 {
    public static int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length;
        int n = dungeon[0].length;
        Integer[][] dp = new Integer[m][n];
        return solve(dungeon, 0, 0, dp);
    }
    public static int solve(int[][] nums, int i, int j, Integer[][] dp){
        if(i >= nums.length || j >= nums[0].length){
            return (int)1e9;
        }
        if(i == nums.length-1 && j == nums[0].length-1){
            if(nums[i][j] <= 0){
                return Math.abs(nums[i][j])+1;
            }else{
                return 1;
            }
        }
        if(dp[i][j] != null){
            return dp[i][j];
        }
        int right = solve(nums, i, j+1, dp);
        int down = solve(nums, i+1, j, dp);
        int ans = Math.min(right, down)-nums[i][j];
        dp[i][j] = ans <= 0 ? 1: ans;
        return dp[i][j];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no. of rows: ");
        int m = sc.nextInt();
        System.out.print("Enter no. of columns: ");
        int n = sc.nextInt();
        int[][] nums = new int[m][n];
        System.out.print("Enter "+m*n+" elements: ");
        for(int i = 0;  i < m; i++){
            for(int j = 0; j < n; j++){
                nums[i][j] = sc.nextInt();
            }
        }
        System.out.println(calculateMinimumHP(nums));
        sc.close();
        
    }
}