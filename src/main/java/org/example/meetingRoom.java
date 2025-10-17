package org.example;

import java.util.Arrays;
import java.util.Comparator;

public class meetingRoom {
    public static void main(String[] args) {
        int[][] intervals = {{0,30},{30,80}};
        System.out.println(find(intervals));

    }
    private static boolean find(int[][] intervals){
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        int end = intervals[0][1];
        for(int i = 1; i < intervals.length; i++){
            if(end > intervals[i][0]){
                return false;
            }
            end = intervals[i][1];
        }
        return true;
    }
}
