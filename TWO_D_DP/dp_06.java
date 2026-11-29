package TWO_D_DP;

import java.util.Scanner;

class dp_06 {
    public static int maxGold(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        Integer[][] dp = new Integer[m][n];
        int ans = Integer.MIN_VALUE;
        for(int i = 0; i < m; i++){
            ans = Math.max(ans, solve(mat, i, 0, dp));
        }
        return ans;
        
    }
    public static int solve(int[][] mat, int i, int j, Integer[][] dp){
        if(i < 0 || i >= mat.length){
            return (int)-1e9;
        }
        if(j == mat.length-1){
            return mat[i][j];
        }
        if(dp[i][j] != null){
            return dp[i][j];
        }
        int upD = mat[i][j]+solve(mat, i-1, j+1, dp);
        int right = mat[i][j]+solve(mat, i, j+1, dp);
        int downD = mat[i][j]+solve(mat, i+1, j+1, dp);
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
        System.out.println(maxGold(nums));
        sc.close();
        
    }
}
