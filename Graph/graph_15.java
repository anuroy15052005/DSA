package Graph;

import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

class Solution {
    public static boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] pair: edges){
            int from = pair[0];
            int to = pair[1];

            adj.get(from).add(to);
            adj.get(to).add(from);
        }
        boolean[] visited = new boolean[n];
        return  bfs(adj, visited, source, destination);

    }
    public static boolean bfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int source, int destination){
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        visited[source] = true;
        while(!q.isEmpty()){
            int node = q.poll();
            if(node == destination){
                return true;
            }
            for(int neighbour : adj.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    q.add(neighbour);
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no. of vertices: ");
        int v = sc.nextInt();
        System.out.print("Enter no. of edges: ");
        int e = sc.nextInt();
        int[][] nums = new int[e][2];
        System.out.print("Enter "+2*e+" elements: ");
        for(int i = 0;  i < e; i++){
            for(int j = 0; j < 2; j++){
                nums[i][j] = sc.nextInt();
            }
        }
        int source = sc.nextInt();
        int destination = sc.nextInt();
        System.out.print(validPath(v, nums, source, destination));
        sc.close();
    }
}
