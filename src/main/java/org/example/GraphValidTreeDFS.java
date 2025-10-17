package org.example;

import java.util.*;

public class GraphValidTreeDFS {
    public static void main(String[] args) {
        int V = 5;
        int[][] edges = {{0,1},{1,2},{1,3},{2,3},{1,4}};
        System.out.println(isValidTree(V, edges));
    }
    private static boolean isValidTree(int V, int[][] edges){
        if(edges.length != V-1) return false;
        List<Set<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < V; i++){
            adj.add(new HashSet<>());
        }
        for(int[] edge : edges){
            int v1 = edge[0];
            int v2 = edge[1];
            adj.get(v1).add(v2);
            adj.get(v2).add(v1);
        }
        boolean[] visited = new boolean[V];
        return dfs(0, -1, adj, visited);
    }

    private static boolean dfs(int child, int parent, List<Set<Integer>> adj, boolean[] visited){
        visited[child] = true;
        for(int neighbour : adj.get(child)){
            if(neighbour == parent) continue;
            if(visited[neighbour]) return false;
            if(!dfs(neighbour, child, adj, visited)) return false;
        }
        return true;
    }
}
