package org.example;
import java.util.Arrays;
import java.util.PriorityQueue;

public class mergeSortedArraysOptimized {
    public static void main(String[] args) {
        int k = 4;
        int[][] arr =  {{1,2,3,4},{2,2,3,4},{5,5,6,6},{7,8,9,9}};
        System.out.println(Arrays.toString(sortArray(arr, k)));
    }
    private static int[] sortArray(int[][] arr, int k) {
        PriorityQueue<PQ> pq = new PriorityQueue<>((p1, p2) ->  Integer.compare(p1.el, p2.el));
        for(int i = 0; i < k; i++){
            pq.add(new PQ(arr[i][0], i, 0));
        }
        int[] res = new int[k*k];
        int i = 0;
        while (!pq.isEmpty()){
            PQ top = pq.remove();
            res[i++] = top.el;
            if(top.col + 1 < k) pq.add(new PQ(arr[top.row][top.col + 1], top.row, top.col + 1));
        }
        return res;
    }
}
class PQ{
    int el;
    int row;
    int col;
    PQ(int el, int row, int col){
        this.el = el;
        this.row = row;
        this.col = col;
    }
}
