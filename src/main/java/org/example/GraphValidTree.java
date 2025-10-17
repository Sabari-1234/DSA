package org.example;

import java.util.*;

public class GraphValidTree {
    public static void main(String[] args) {
        int V = 3;
        int[][] edges = {{0,1},{1,2},{0,2}};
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
        Queue<int[]> que = new LinkedList<>();
        que.add(new int[]{0,-1});
        visited[0] = true;
        while (!que.isEmpty()){
            int[] cur = que.remove();
            int top = cur[0];
            int parent = cur[1];
            for(int child : adj.get(top)){
                if(child == parent) continue;
                if(visited[child]) return false;
                que.add(new int[]{child,top});
                visited[child] = true;
            }
        }
        return true;
    }
}
