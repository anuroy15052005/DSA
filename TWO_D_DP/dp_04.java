package TWO_D_DP;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class dp_04 {
    public static int minimumTotal(List<List<Integer>> triangle) {
        Integer[][] dp = new Integer[triangle.size()][triangle.size()];
        return solve(triangle, 0, 0, dp);
    }
    public static int solve(List<List<Integer>> list, int i, int j, Integer[][] dp){
        if(i == list.size()-1){
            return list.get(i).get(j);
        }
        if(dp[i][j] != null){
            return dp[i][j];
        }
        int down = list.get(i).get(j) + solve(list, i+1, j, dp);
        int diagonal = list.get(i).get(j) + solve(list, i+1, j+1, dp);
        dp[i][j] = Math.min(down, diagonal);
        return dp[i][j];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<List<Integer>> triangle = new ArrayList<>();
        for(int i = 0; i < n; i++){
            List<Integer> curr = new ArrayList<>();
            for(int j = 0; j <= i; j++){
                curr.add(sc.nextInt());
            }
            triangle.add(curr);
        }
        System.out.print(minimumTotal(triangle));
        sc.close();
    }
}
