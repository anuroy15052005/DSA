package Graph;

import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;
class Solution {
    public static int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int count = 0;
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                count++;
                bfs(isConnected, visited, i);
            }
        }
        return count;
    }
    public static void bfs(int[][] grid, boolean[] visited, int i){
        int n = grid.length;
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        visited[i]=true;
        while(!q.isEmpty()){
            int node = q.poll();
            for(int j = 0; j < n; j++){
                if(grid[node][j] == 1 && (!visited[j])){
                    visited[j] = true;
                    q.add(j);
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices (n): ");
        int n = sc.nextInt();

        int[][] isConnected = new int[n][n];

        System.out.println("Enter the " + n + "x" + n + " adjacency matrix (0s and 1s):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                isConnected[i][j] = sc.nextInt();
            }
        }
        System.out.println("Number of Provinces: " + findCircleNum(isConnected));
        sc.close();
    }
}