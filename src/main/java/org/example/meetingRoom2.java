package org.example;

import java.util.Arrays;

public class meetingRoom2 {
    public static void main(String[] args) {
        int[][] intervals = {{1,5},{2,4},{3,5}};
        System.out.println(find(intervals));

    }
    private static int find(int[][] intervals){
        int n = intervals.length;
        int[] start = new int[n];
        int[] end = new int[n];
        int i = 0;
        for(int[] interval : intervals){
            start[i++] = interval[0];
        }
        i = 0;
        for(int[] interval : intervals){
            end[i++] = interval[1];
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int count = 0;
        int maxCount = 0;

        int startPoint = 0;
        int endPoint = 0;

        while(startPoint < n){
            if(start[startPoint] < end[endPoint]){
                count ++;
                maxCount = Math.max(count,maxCount);
                startPoint ++;
            }
            else{
                count--;
                endPoint++;
            }
        }
        return maxCount;
    }
}
