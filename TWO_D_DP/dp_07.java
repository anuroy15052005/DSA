package TWO_D_DP;

import java.util.Scanner;

// m == grid.length
// n == grid[i].length
// 2 <= m, n <= 50
// grid consists of distinct integers from 0 to m * n - 1
// moveCost.length == m * n
// moveCost[i].length == n
// 1 <= moveCost[i][j] <= 100

class dp_07 {
    public static int minPathCost(int[][] grid, int[][] moveCost) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                dp[i][j] = -1;
            }
        }
        int ans = Integer.MAX_VALUE;
        for(int j = 0; j < grid[0].length; j++){
            ans = Math.min(ans, solve(grid, moveCost, 0, j, dp));
        }
        return ans;
    }
    public static int solve(int[][] grid, int[][] moveCost, int i, int j, int[][] dp){
        if(i == grid.length-1){
            return grid[i][j];
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        int minNextCost = (int)1e9;
        for(int nextCol = 0; nextCol < grid[0].length; nextCol++){
            int stepCost = moveCost[grid[i][j]][nextCol]+solve(grid, moveCost, i+1, nextCol, dp);
            minNextCost = Math.min(minNextCost, stepCost);
        }
        dp[i][j] = grid[i][j]+minNextCost;
        return dp[i][j];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no. of rows: ");
        int m = sc.nextInt();
        System.out.print("Enter no. of columns: ");
        int n = sc.nextInt();
        int[][] grid = new int[m][n];
        System.out.print("Enter "+m*n+" elements: ");
        for(int i = 0;  i < m; i++){
            for(int j = 0; j < n; j++){
                grid[i][j] = sc.nextInt();
            }
        }
        System.out.print("Enter no. of rows: ");
        int x = sc.nextInt();
        System.out.print("Enter no. of columns: ");
        int y = sc.nextInt();
        int[][] moveCost = new int[x][y];
        System.out.print("Enter "+x*y+" elements: ");
        for(int i = 0;  i < x; i++){
            for(int j = 0; j < y; j++){
                moveCost[i][j] = sc.nextInt();
            }
        }
        System.out.println(minPathCost(grid, moveCost));
        sc.close();
    }
}
