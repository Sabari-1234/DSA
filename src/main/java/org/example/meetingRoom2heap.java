package org.example;
import java.util.PriorityQueue;

public class meetingRoom2heap {
    public static void main(String[] args) {
        int[][] intervals = {{1,5},{2,4},{3,5}};
        System.out.println(find(intervals));

    }
    private static int find(int[][] intervals){

        PriorityQueue<Integer> start = new PriorityQueue<>();
        PriorityQueue<Integer> end = new PriorityQueue<>();
        for(int[] interval : intervals){
            start.add(interval[0]);
            end.add(interval[1]);
        }

        int count = 0;
        int maxCount = 0;

        while(!start.isEmpty() && !end.isEmpty()){
            if(start.peek() < end.peek()){
                count ++;
                maxCount = Math.max(count,maxCount);
                start.poll();
            }
            else{
                count--;
                end.poll();
            }
        }
        return maxCount;
    }
}
