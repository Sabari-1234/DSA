package org.example;

import java.util.HashSet;
import java.util.Set;

public class WordSearch {
    public static void main(String[] args) {
        WordSearch obj = new WordSearch();
        char[][] board = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        String word = "ABCB";
        System.out.println(obj.exist(board, word));
    }
    public boolean exist(char[][] board, String word) {
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(word.charAt(0) == board[i][j]){
                    Set<String> visited = new HashSet<>();
                    visited.add(i+""+j);
                    if(find(i, j, 1, word, board, visited)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    private boolean find(int row, int col, int index, String word, char[][] board, Set<String> visited){

        if(index == word.length()){
            return true;
        }

        int[][] dir = {{0,1}, {0,-1}, {1,0}, {-1,0}};

        for(int[] d : dir){
            int newRow = row + d[0];
            int newCol = col + d[1];
            if(newRow < board.length && newCol < board[0].length && newRow >= 0 && newCol >= 0) {
                if (word.charAt(index) == board[newRow][newCol] && !visited.contains(newRow + "" + newCol)) {
                    Set<String> newVisited = new HashSet<>(visited);
                    newVisited.add(newRow + "" + newCol);
                    if(find(newRow, newCol, index + 1, word, board,  new HashSet<>(newVisited))){
                        return true;
                    }
                }
            }
        }

        return false;
    }
}
