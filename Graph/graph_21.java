package Graph;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class graph_21 {
    static class Pair{
        int row;
        int col;
        Pair(int row, int col){
            this.row = row;
            this.col = col;
        }
    }

    public static int graph(int[][] grid){
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;
        boolean[][] visited = new boolean[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1 && !visited[i][j]){
                    count++;
                    bfs(grid, visited, i, j);
                }
            }
        }
        return count;
        
        
    }
    public static void bfs(int[][] grid, boolean[][] visited, int sR, int sC){
        int m = grid.length;
        int n = grid[0].length;
        int[] dR = {-1, 1, 0, 0};
        int[] dC = {0, 0, -1, 1};

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(sR, sC));
        visited[sR][sC]=true;

        while(!q.isEmpty()){
            Pair curr = q.poll();

            int row = curr.row;
            int col = curr.col;

            for(int i = 0; i < 4; i++){
                int nr = row+dR[i];
                int nc = col+dC[i];
                if(nr >= 0 && nr < m && nc >= 0 && nc < n && !visited[nr][nc] && grid[nr][nc]==1){
                    visited[nr][nc]=true;
                    q.add(new Pair(nr, nc));
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] grid = new int[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                grid[i][j] = sc.nextInt();
            }
        }
        System.out.print(graph(grid));
        sc.close();
    }
}
