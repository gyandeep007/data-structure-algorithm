package com.neetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeOverlappingInterval {

    public static List<List<Integer>> solve(int[][] intervals){
        Arrays.sort(intervals, Comparator.comparingInt((int[] a)->a[0]).thenComparing((int[] a)->a[1]));
        List<List<Integer>> output = new ArrayList<>();
        output.add(Arrays.asList(intervals[0][0],intervals[0][1]));
        int index=0;
        for (int i=1;i<intervals.length;i++){
            int prevEventEnd = output.get(index).get(1);
            int currentEventStart = intervals[i][0];
            int currentEventEnd = intervals[i][1];
            if(prevEventEnd>=currentEventStart){
                output.get(index).set(1,Math.max(prevEventEnd,currentEventEnd));
            }else {
                output.add(Arrays.asList(intervals[i][0],intervals[i][1]));
                index++;
            }
        }
       return output;

    }
}
