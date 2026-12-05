package Graph;

import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
;public class graph_09 {
    public static void graph(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        boolean[] visited = new boolean[v];
        bfs(adj, visited);
        
    }
    public static void bfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited){
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        visited[0] = true;

        while(!q.isEmpty()){
            int node = q.poll();
            System.out.print(node+" ");
            for(int neighbour: adj.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    q.add(neighbour);
                }
            }
        }
    }
    public static void main(String[] args) {
        int v = 5;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < v; i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(0).add(4);
        adj.get(1).add(3);
        adj.get(1).add(2);
        adj.get(2).add(0);
        adj.get(3).add(2);
        adj.get(4).add(1);
        adj.get(2).add(3);
        graph(adj);
    }
}
