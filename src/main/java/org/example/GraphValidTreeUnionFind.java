package org.example;

public class GraphValidTreeUnionFind {
    public static void main(String[] args) {
        int V = 5;
        int[][] edges = {{0, 1}, {0, 2}, {0, 3},{1,4}};
        if(edges.length != V - 1) {
            System.out.println(false);
            return;
        }
        UnionFind uf = new UnionFind(V);
        for (int[] edge : edges) {
            if(!uf.union(edge[0],edge[1])) {
                System.out.println(false);
                return;
            }
        }
        System.out.println(true);
    }
}
class UnionFind{
    int[] parent;
    int[] rank;
    UnionFind(int length){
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
        if(rank[parX] < rank[parY]) parent[parX] = parY;
        else if(rank[parX]>rank[parY]) parent[parY] = parX;
        else {
            parent[parY] = parX;
            rank[parX]++;
        }
        return true;
    }
}
