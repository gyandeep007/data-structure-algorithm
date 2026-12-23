package com.grokking.mergedintervals;

import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void mergeIntervals() {
        int[][] intervals = {
                {1,5},
                {3,7},
                {4,6}
        };
        Utility.print2DArray(Problem.mergeIntervals(intervals),"","");
    }

    @Test
    void insertInterval() {

        int[][] existingIntervals = {
                {1,2},{3,4},{5,8},{9,15}
        };
        int[] newInterval = {16,17};
        Utility.print2DArray(Problem.insertInterval(existingIntervals,newInterval),"","");
    }

    @Test
    void intervalsIntersection() {
       int[][] a= {{1,4},{5,6},{7,8},{9,15}};
       int[][] b= {{2,4},{5,7},{9,15}};
       Utility.print2DArray(Problem.intervalsIntersection(a,b),"","");
    }

    @Test
    void countDays() {
        int days = 12;
        int[][] meetings = {{5,6},{9,11},{1,3}};
        System.out.println(Problem.countDays(days,meetings));
    }

    @Test
    void eraseOverlapIntervals() {
        int[][] intervals = {
                {1,100},
                {11,22},
                {1,11},
                {2,12}
        };
        System.out.println(Problem.eraseOverlapIntervals(intervals));
    }
}
