package TWO_D_DP;

import java.util.Scanner;
class dp_011 {
    public static int minFallingPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Integer[][] dp = new Integer[m][n];
        int ans = (int)1e9;
        for(int j = 0; j < m; j++){
            ans = Math.min(ans, solve(grid, 0, j, dp));
        }
        return ans;
    }
    public static int solve(int[][] grid, int i, int j, Integer[][] dp){
        int m = grid.length;
        if(i == m-1){
            return grid[i][j];
        }
        if(dp[i][j] != null){
            return dp[i][j];
        }
        int minPath = (int)1e9;
        for(int col = 0; col < m; col++){
            if(col == j){
                continue;
            }
            minPath = Math.min(minPath, solve(grid, i+1, col, dp));
        }
        dp[i][j] = grid[i][j]+minPath;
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
        System.out.println(minFallingPathSum(nums));
        sc.close();
        
    }
}
