package TWO_D_DP;

import java.util.Scanner;
class dp_08 {
    public static int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        Integer[][][] dp = new Integer[m][n][maxMove+1];
        return solve(m, n, maxMove, startRow, startColumn, dp);
    }
    public static int solve(int m, int n, int k, int i, int j, Integer[][][] dp){
        if(k < 0){
            return 0;
        }
        if(i < 0 || j < 0 || i >= m || j >= n){
            return 1;
        }
        if(dp[i][j][k] != null){
            return dp[i][j][k];
        }
        int up = solve(m, n, k-1, i-1, j, dp);
        int down = solve(m, n, k-1, i+1, j, dp);
        int left = solve(m, n, k-1, i, j-1, dp);
        int right = solve(m, n, k-1, i, j+1, dp);
        dp[i][j][k] = (int)(((long)up+down+left+right)%1000000007);
        return dp[i][j][k];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int maxMove = sc.nextInt();
        int startRow = sc.nextInt();
        int startColumn = sc.nextInt();
        System.out.println(findPaths(m, n, maxMove, startRow, startColumn));
        sc.close();
    }
}