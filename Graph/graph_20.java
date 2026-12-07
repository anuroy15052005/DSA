package Graph;

import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

class graph_20 {
    int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < V; i++){
            adj.add(new ArrayList<>());
        }
        for(ArrayList<Integer> pair: edges){
            int from = pair.get(0);
            int to = pair.get(1);
            
            adj.get(from).add(to);
            adj.get(to).add(from);
            
        }
        boolean[] visited = new boolean[V];
        int count = 0;
        for(int i = 0; i < V; i++){
            if(!visited[i]){
                count++;
                bfs(adj, visited, i);
            }
        }
        return count;
        
    }
    public void bfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int start){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        visited[start]=true;
        while(!q.isEmpty()){
            int node = q.poll();
            for(int neighbour: adj.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    q.add(neighbour);
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices (V): ");
        int v = sc.nextInt();
        System.out.print("Enter number of edges (E): ");
        int e = sc.nextInt();

        ArrayList<ArrayList<Integer>> edges = new ArrayList<>();

        System.out.println("Enter each edge (u v):");
        for (int i = 0; i < e; i++) {
            ArrayList<Integer> innerList = new ArrayList<>();
            innerList.add(sc.nextInt());
            innerList.add(sc.nextInt());
            edges.add(innerList);
        }

        graph_20 obj = new graph_20();
        int result = obj.countConnected(v, edges);

        System.out.println("Connected Components: " + result);
        sc.close();
    }
}
