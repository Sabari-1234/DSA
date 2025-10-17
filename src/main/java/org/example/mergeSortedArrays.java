package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class mergeSortedArrays {
    public static void main(String[] args) {
       int k = 4;
       int[][] arr =  {{1,2,3,4},{2,2,3,4},{5,5,6,6},{7,8,9,9}};
        System.out.println(Arrays.toString(sortArray(arr, k)));
    }
    private static int[] sortArray(int[][] arr, int k){
        ArrayList<Integer> res = new ArrayList<>();
        for(int i = 0; i < k; i++){
            ArrayList<Integer> res2 = new ArrayList<>();
            int j = 0;
            int j2 = 0;
            while(!res.isEmpty() && j < k && j2 < res.size() ){
                int el1 = arr[i][j];
                int el2 = res.get(j2);
                if(el1 <= el2){
                    res2.add(el1);
                    j++;
                }
                else{
                    res2.add(el2);
                    j2++;
                }
            }

            while(j < k) {
                res2.add(arr[i][j++]);
            }

            while(!res.isEmpty() && j2 < res.size()) {
                res2.add(res.get(j2++));
            }
            res = new ArrayList<>(res2);

        }
        return Arrays.stream(res.toArray()).mapToInt(a-> (int) a).toArray();
    }
}
