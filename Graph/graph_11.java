package Graph;

import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
public class graph_11 {
    public static void graph(ArrayList<ArrayList<Integer>> adj, int v){
        boolean[] visited = new boolean[v];
        for(int i = 0; i < v; i++){
            if(!visited[i]){
                bfs(adj, visited, i);
            }
        }
    }
    public static void bfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int start){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        visited[start]=true;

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
        int v = 7;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < v; i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(1).add(2);
        adj.get(2).add(1);

        adj.get(3).add(4);
        adj.get(4).add(3);

        adj.get(5).add(6);
        adj.get(6).add(5);

        graph(adj, v);
    }
}
