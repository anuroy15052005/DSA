package TWO_D_DP;

import java.util.Scanner;

class dp_10 {
    public static int maxMoves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        for(int i =  0; i < m; i++){
            for(int j = 0; j < n; j++){
                dp[i][j] = -1;
            }
        }
        int ans = -(int)1e9;
        for(int i = 0; i < m; i++){
            ans = Math.max(ans, solve(grid, i, 0, dp));
        }
        return ans;
    }
    public static int solve(int[][] grid, int i, int j, int[][] dp){
        int m = grid.length;
        int n = grid[0].length;
        if(i < 0 || i >= m){
            return 0;
        }
        if(j == n-1){
            return 0;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        int upD = 0;
        if(i > 0 && grid[i][j] < grid[i-1][j+1]){
            upD = 1 + solve(grid, i-1, j+1, dp);
        }
        int right = 0;
        if(grid[i][j] < grid[i][j+1]){
            right = 1 + solve(grid, i, j+1, dp);
        }
        int downD = 0;
        if(i < m-1 && grid[i][j] < grid[i+1][j+1]){
            downD = 1 + solve(grid, i+1, j+1, dp);
        }
        dp[i][j] = Math.max(upD, Math.max(right, downD));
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
        System.out.println(maxMoves(nums));
        sc.close();
        
    }
}
