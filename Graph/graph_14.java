package Graph;

import java.util.List;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;
class Solution {
    public static boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        bfs(rooms, visited);
        for(int i = 0; i < n; i++){
            if(visited[i] == false){
                return false;
            }
        }
        return true;
    }
    public static void bfs(List<List<Integer>> adj, boolean[] visited){
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        visited[0]=true;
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
        int r = sc.nextInt();
        List<List<Integer>> lst = new ArrayList<>();
        for (int i = 0; i < r; i++) {
            System.out.print("Enter elements for row " + (i + 1) + " (space-separated): ");
            String[] parts = sc.nextLine().trim().split("\\s+");
            
            List<Integer> innerList = new ArrayList<>();
            for (String part : parts) {
                if (!part.isEmpty()) {
                    innerList.add(Integer.parseInt(part));
                }
            }
            lst.add(innerList);
        }

        System.out.println("List of lists: " + lst);
        sc.close();
    }
}
