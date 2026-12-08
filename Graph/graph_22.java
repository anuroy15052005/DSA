package Graph;

import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

public class graph_22 {
    static class Pair{
        int row;
        int col;
        Pair(int row, int col){
            this.row=row;
            this.col=col;
        }
    }
    public static int[][] floodFill(int[][] image, int sr, int sc, int color){
        if(image[sr][sc] == color){
            return image;
        }
        int originalColor=image[sr][sc];
        int m = image.length;
        int n = image[0].length;
        boolean[][] visited = new boolean[m][n];
        int[] dR = {-1, 1, 0, 0};
        int[] dC = {0, 0, -1, 1};
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(sr, sc));
        image[sr][sc] = color;
        visited[sr][sc]=true;
        while(!q.isEmpty()){
            Pair curr = q.poll();
            int row = curr.row;
            int col = curr.col;

            for(int i = 0; i < 4; i++){
                int nr = row+dR[i];
                int nc = col+dC[i];
                if(nr >= 0 && nr < m && nc >= 0 && nc < n && !visited[nr][nc] && image[nr][nc] == originalColor){
                    visited[nr][nc]=true;
                    image[nr][nc]=color;
                    q.add(new Pair(nr, nc));
                }
            }
        }
        return image;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] image = new int[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                image[i][j]=sc.nextInt();
            }
        }
        int sR = sc.nextInt();
        int sC = sc.nextInt();
        int color = sc.nextInt();
        int[][] ans = floodFill(image, sR, sC, color);
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
