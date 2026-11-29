package TWO_D_DP;

import java.util.Scanner;

class dp_05 {
    public static int minFallingPathSum(int[][] matrix) {
        Integer[][] dp = new Integer[matrix.length][matrix[0].length];
        int ans = Integer.MAX_VALUE;
        for(int j = 0; j < matrix.length; j++){
            ans = Math.min(ans, solve(matrix, 0, j, dp));
        }
        return ans;
    }
    public static int solve(int[][] mat, int i, int j, Integer[][] dp){
        if(j < 0 || j >= mat[0].length){
            return (int)1e9;
        }
        if(i == mat.length-1){
            return mat[i][j];
        }
        if(dp[i][j] != null){
            return dp[i][j];
        }
        int left_d = mat[i][j] + solve(mat, i+1, j-1, dp);
        int down = mat[i][j] + solve(mat, i+1, j, dp);
        int right_d = mat[i][j] + solve(mat, i+1, j+1, dp);

        dp[i][j] = Math.min(left_d, Math.min(down, right_d));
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