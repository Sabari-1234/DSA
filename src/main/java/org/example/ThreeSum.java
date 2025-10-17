package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public static void main(String[] args) {
        int[] nums = {5,7,10,-7,-7,6,1,1,-2,5,-4,0};
        System.out.println(threeSum(nums));

    }
    private static List<List<Integer>> threeSum(int[] nums){
        List<List<Integer>> resultList = new ArrayList<>();

        if(nums.length < 3){
            return resultList;
        }

        Arrays.sort(nums);

        int leftStatic = 0;

        while (leftStatic < nums.length-2) {
            int left = leftStatic + 1;
            int right = nums.length-1;
            while(left < right) {
                if (nums[left] + nums[right] == -nums[leftStatic]) {
                    resultList.add(Arrays.asList(nums[leftStatic],nums[left],nums[right]));
                    while(nums[right] == nums[right - 1])
                        right--;
                    right--;
                    while(nums[left] == nums[left + 1])
                        left++;
                    left++;
                }
                else if(nums[left] + nums[right] < -nums[leftStatic]){
                    left++;
                }
                else {
                    right--;
                }
            }

            while (nums[leftStatic] == nums[leftStatic + 1])
                leftStatic++;
            leftStatic++;
        }
        return resultList;
    }
}
