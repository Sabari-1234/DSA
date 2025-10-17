package org.example;

public class ConnectedComponent {
    public static void main(String[] args) {
        int[][] edges = {{0, 1}, {1, 2}, {2, 3}, {4, 5}};
        int n = 7;

        Union uf = new Union(n);
        int components = n;  // start with n isolated vertices

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            if (uf.union(u, v)) { // only reduce if they were in different sets
                components--;
            }
        }
        System.out.println(components);
    }
}

class Union{
    int[] parent;
    int[] rank;
    Union(int length){
        parent = new int[length];
        rank = new int[length];
        for(int i = 0; i < length; i++){
            parent[i] = i;
            rank[i] = 0;
        }
    }

    public int find(int i){
        if(parent[i] != i){
            parent[i] = find(parent[i]);
        }
        return parent[i];
    }

    public boolean union(int x, int y){
        int parX = find(x);
        int parY = find(y);
        if(parX == parY) return false;
        if(rank[parX] < rank[parY]) parent[x] = parY;
        else if(rank[parX]>rank[parY]) parent[y] = parX;
        else {
            parent[y] = parX;
            rank[parX]++;
        }
        return true;
    }
}
