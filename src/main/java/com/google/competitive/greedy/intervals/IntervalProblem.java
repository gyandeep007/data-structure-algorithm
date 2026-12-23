package com.google.competitive.greedy.intervals;

import org.apache.commons.lang3.tuple.Pair;

import java.util.Arrays;
import java.util.Comparator;

public class IntervalProblem {

    //activity selection problem
    public static int solve1(int[][] intervals){
        int currCount=0;
        int maxSoFar=Integer.MIN_VALUE;
        Pair<Integer,Integer>[] events = new Pair[intervals.length*2];
        int index=0;
        for (int i = 0; i <intervals.length ; i++) {
            events[index++]= Pair.of(intervals[i][0],0);
            events[index++]= Pair.of(intervals[i][1],1);

        }

        Comparator<Pair<Integer,Integer>> eventComparator = Comparator.comparingInt((Pair<Integer,Integer> p)->p.getKey())
                                                                                .thenComparing((Pair<Integer,Integer> p)->p.getValue());
        Arrays.sort(events,eventComparator);
        for (Pair<Integer,Integer> event:events){
            if(event.getValue()==0)
                currCount++;
            else
                currCount--;
            maxSoFar = Math.max(maxSoFar,currCount);
        }
        return maxSoFar;
    }
}
