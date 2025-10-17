package org.example;

import java.util.*;

public class UniqueIslandsDfs {
    public static void main(String[] args) {
        int[][] grid = {
                {1, 1, 0,0},
                {1, 0, 1,1},
                {0, 0, 1,0}};
        find(grid);


    }

    private static void find(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        Set<ArrayList<String>> shapes = new HashSet<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j] == 1 && !visited[i][j]){
                    ArrayList<String> shape = new ArrayList<>();
                    dfs(i,j,m,n,grid,visited,i,j,shape);
                    shapes.add(shape);
                }
            }
        }
        System.out.println(shapes.size());
    }
    private static void dfs(int row, int col, int m, int n, int[][] grid, boolean[][] visited, int row0, int col0, ArrayList<String> shape ){
        shape.add((row-row0)+" "+(col-col0));
        visited[row][col] = true;
        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};
        for(int[] d : dir){
            int newRow = row + d[0];
            int newCol = col + d[1];
            if(newRow >=0 && newRow < m && newCol >= 0 && newCol < n && grid[newRow][newCol] == 1 && !visited[newRow][newCol]){
                dfs(newRow,newCol,m,n,grid,visited, row0, col0, shape);
            }
        }
    }
}
