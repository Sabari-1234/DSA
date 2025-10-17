package org.example;

import java.util.*;

public class uniqueIslands {
    public static void main(String[] args) {
        int[][] grid = {
                {1, 1, 0},
                {1, 0, 1},
                {0, 1, 1}};
        find(grid);
    }

    private static void find(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> que = new LinkedList<>();
        boolean[][] visited = new boolean[m][n];

        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};

        Set<ArrayList<ArrayList<ArrayList<Integer>>>> shapes = new HashSet<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j] == 1 && !visited[i][j]){
                    que.add(new int[]{i,j});
                    ArrayList<ArrayList<ArrayList<Integer>>> shape = new ArrayList<>();
                    while (!que.isEmpty()){
                        int[] top = que.remove();
                        int row = top[0];
                        int col = top[1];
                        visited[row][col] = true;
                        ArrayList<ArrayList<Integer>> dirs = new ArrayList<>();
                        for(int[] d : dir){
                            int newRow = row + d[0];
                            int newCol = col + d[1];
                            if(newRow >=0 && newRow < m && newCol >= 0 && newCol < n && grid[newRow][newCol] == 1 && !visited[newRow][newCol]){
                                que.add(new  int[] {newRow,newCol});
                                dirs.add(new ArrayList<>(Arrays.asList(d[0],d[1])));
                            }
                        }
                        if(!dirs.isEmpty()) shape.add(dirs);
                    }
                    shapes.add(shape);
                }
            }
        }
        System.out.println(shapes.size());
    }
}
