package org.example;

import java.util.*;

public class Island {
    public static void main(String[] args) {
        int[][] heights = {{1,2,2,3,5},{3,2,3,4,4},{2,4,5,3,1},{6,7,1,4,5},{5,1,1,2,4}};
        int m = heights.length;
        int n = heights[0].length;
        List<List<Integer>>tiles =tileFinder(heights, m, n);
        System.out.println(tiles);
    }
    private static List<List<Integer>> tileFinder( int[][] heights, int m, int n){
        List<List<Integer>> tiles = new ArrayList<>();
        Queue<ArrayList<Integer>> que = new LinkedList<>();
        Set<ArrayList<Integer>> visited = new HashSet<>();
        boolean dp[][] = new boolean[m][n];
        for(int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                visited.clear();
                if(dp(visited, i, j, dp, heights).equals(new ArrayList<>(Arrays.asList(i,j)))){
                    tiles.add(new ArrayList<>(Arrays.asList(i, j)));
                }
            }
        }
        return tiles;

    }


    private static ArrayList<Integer> dp(Set<ArrayList<Integer>> visited, int row, int col, boolean[][] dp,int[][] heights){
        ArrayList<Integer> ele = new ArrayList<>(Arrays.asList(row, col));
        boolean leftOrTop = false;
        boolean rightOrBottom = false;
        if((col == 0 || row == 0) || (col == dp.length-1 || row == dp.length-1)) return new ArrayList<>(Arrays.asList(row,col));
        if(visited.contains(ele)){
            return new ArrayList<>(Arrays.asList(row,col));
        }

        visited.add(ele);

        ArrayList<Integer> val;
        if(heights[row][col] >= heights[row][col+1]){
            val = dp(visited, row, col+1, dp, heights);
            if(val.get(0) == 0 || val.get(1) == 0) leftOrTop = true;
            if(val.get(0) == heights.length-1 || val.get(1) == heights[0].length-1) rightOrBottom = true;
        }

        if(heights[row][col] >= heights[row-1][col]){
            val = dp(visited, row-1, col, dp, heights);
            if(val.get(0) == 0 || val.get(1) == 0) leftOrTop = true;
            if(val.get(0) == heights.length-1 || val.get(1) == heights[0].length) rightOrBottom = true;
        }



        if(heights[row][col] >= heights[row][col-1]){
            val = dp(visited, row, col-1, dp, heights);
            if(val.get(0) == 0 || val.get(1) == 0) leftOrTop = true;
            if(val.get(0) == heights.length-1 || val.get(1) == heights[0].length-1) rightOrBottom = true;
        }

        if(heights[row][col] >= heights[row+1][col]){
            val = dp(visited, row+1, col, dp, heights);
            if(val.get(0) == 0 || val.get(1) == 0) leftOrTop = true;
            if(val.get(0) == heights.length-1 || val.get(1) == heights[0].length-1) rightOrBottom = true;
        }

        if(leftOrTop && rightOrBottom){
            return new ArrayList<>(Arrays.asList(row,col));
        }
        return new ArrayList<>(Arrays.asList(-1,-1));
    }

}
