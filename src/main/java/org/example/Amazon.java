package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class Amazon {
    public static void main(String[] args) {
        int[] points = {5,2,1,2};
        int[] values = {3,2,3,4,4,2,2};
        findFairDistribution(points,values);
    }

    private static void findFairDistribution(int[] points, int[] values) {
        int[] pointsCopy = points.clone();
        ArrayList<Integer>al = new ArrayList<>();
        al.sort((a,b)->a-b);
        Arrays.sort(pointsCopy);
        Arrays.sort(values);
        int i = 0, j = 0;
        int[] result = new int[pointsCopy.length];
        int index = 0;
        while (i < pointsCopy.length && j < values.length) {
            if (i == pointsCopy.length - 1 || pointsCopy[i] != pointsCopy[i + 1]) {
                result[index] = values[j];
                index++;
                i++;
                j++;
            } else {
                int count = 0;
                while (pointsCopy[i] != pointsCopy[i + 1]) {
                    i++;
                    count++;
                    boolean find = false;
                    int dupCount = count;
                    while (!find) {
                        if (values[j] != values[j + 1]) {
                            j++;
                        } else {
                            while (values[j] == values[j + 1]) {
                                dupCount--;
                                j++;
                                if (dupCount == 0) {
                                    find = true;
                                    break;
                                }
                            }
                        }
                        if (dupCount != 0) {
                            dupCount = count;
                        }
                    }

                    while (count >= 0) {
                        result[index] = values[j - 1];
                        index++;
                        count--;
                    }
                }
            }

        }
        System.out.println(Arrays.toString(result));
    }}
