package com.grokking.mergedintervals;

import java.util.*;

public class Problem {
    public static int[][] mergeIntervals(int[][] intervals) {
        // Replace this placeholder return statement with your code

        List<int[]> output = new ArrayList<>();

        output.add(intervals[0]);
        int prev=0;
        for(int i=1;i<intervals.length;i++){
            int currentStart = intervals[i][0];
            int currentEnd = intervals[i][1];
            int prevEnd = output.get(prev)[1];
            if(prevEnd<currentStart){
               output.add(intervals[i]);
               prev++;
            }else{
                output.get(prev)[1]=Math.max(currentEnd,prevEnd);
            }
        }


        return output.toArray(new int[output.size()][]);
    }
     //Insert Interval
     public static int[][] insertInterval(int[][] existingIntervals, int[] newInterval) {

         // Replace this placeholder return statement with your code
         List<int[]> output = new ArrayList<>();
         int index=0;
         int i=0;
         while (i<existingIntervals.length){
             int[] existingInterval = existingIntervals[i];
             if(existingInterval[0]<newInterval[0]){
                 output.add(existingInterval);
                 i++;
                 continue;
             }
             break;
         }

         if(output.isEmpty() || output.get(output.size()-1)[1]<newInterval[0]){
             output.add(newInterval);
         }else{
             output.get(output.size()-1)[1] = Math.max(output.get(output.size()-1)[1],newInterval[1]);
         }
         while (i<existingIntervals.length){
             if(output.get(output.size()-1)[1]<existingIntervals[i][0]){
                 output.add(existingIntervals[i]);
             }else {
                 output.get(output.size()-1)[1] = Math.max(output.get(output.size()-1)[1],existingIntervals[i][1]);
             }
             i++;
         }
         return output.toArray(new int[0][0]);

     }

    private static boolean isOverlap(int[] first,int[] second){
        return inBetween(first[0],second)||inBetween(first[1],second)||
                inBetween(second[0],first)||inBetween(second[1],first);
    }

    private static boolean inBetween(int val,int[] interval){
        return val>=interval[0] && val <= interval[1];
    }

    //Interval List Intersections
//    public static int[][] intervalsIntersection(int[][] intervalLista, int[][] intervalListb) {
//        // Replace this placeholder return statement with your code
//        int i=0;
//        int j=0;
//        List<int[]> output = new ArrayList<>();
//        while (i<intervalLista.length && j<intervalListb.length){
//            if(intervalLista[i][1]>=intervalListb[j][0]
//              || intervalListb[j][1]>=intervalLista[i][0]){
//                int[] intersection = {Math.max(intervalLista[i][0],intervalListb[j][0]),
//                                      Math.min(intervalLista[i][1],intervalListb[j][1])};
//                output.add(intersection);
//            }
//            if(intervalLista[i][1]<intervalListb[j][1]){
//                i++;
//            }else if(intervalLista[i][1]==intervalListb[j][1]){
//                i++;j++;
//            }else{
//         j++;
//            }
//        }
//        return output.toArray(new int[0][0]);
//    }

    public static int[][] intervalsIntersection(int[][] intervalLista, int[][] intervalListb) {
        // Replace this placeholder return statement with your code
        int i=0;
        int j=0;
        List<int[]> output = new ArrayList<>();
        while (i<intervalLista.length && j<intervalListb.length){
            int start = Math.max(intervalLista[i][0],intervalListb[j][0]);
            int end = Math.min(intervalLista[i][1],intervalListb[j][1]);
            if(start<=end)
            {
                int[] intersection = {start,end};
                output.add(intersection);
            }
            if(intervalLista[i][1]<intervalListb[j][1]){
                i++;
            }else{
                j++;
            }
        }
        return output.toArray(new int[0][0]);
    }


    public static List<Interval> employeeFreeTime(List<List<Interval>> schedule) {

        // Replace this placeholder return statement with your code
        PriorityQueue<Interval> intervals = new PriorityQueue<>(Comparator.comparingInt((Interval o) -> o.start)
                                                       .thenComparing(o->o.end));
        List<Interval> output = new ArrayList<>();
        for (List<Interval> employeeSchedule:schedule){
            for (Interval interval:employeeSchedule){
               intervals.add(interval);
            }
        }

        Interval previousInterval = intervals.poll();
        while (!intervals.isEmpty()){
            Interval current = intervals.poll();
            if(previousInterval.end< current.start){
                output.add(new Interval(previousInterval.end, current.start));
            }
            int maxEnd = Math.max(previousInterval.end, current.end);
            previousInterval = current;
            previousInterval.end = maxEnd;
        }


        return output;
    }

    //Count Days Without Meetings
    public static int countDays(int days, int[][] meetings) {
        Arrays.sort(meetings,Comparator.comparingInt((int[] meeting)->meeting[0])
                                       .thenComparing(meeting->meeting[1]));

        Arrays.sort(meetings,Comparator.comparingInt((int[] interval)->interval[0]).thenComparing(interval->interval[1]));

        int i=1;
        int count=0;
        List<int[]> output = new ArrayList<>();
        output.add(meetings[0]);

        while (i<meetings.length){
            int[] current = meetings[i];
            int[] previous = output.get(output.size()-1);
            if(previous[1]>=current[0]){
                previous[1] = Math.max(previous[1],current[1]);

            }else{

               output.add(current);
            }
            i++;

        }
        for (int[] interval:output){
            count+=interval[1]-interval[0]+1;
        }


        return days-count;
    }

   static class Interval{
        int start;
        int end;
        boolean closed;
        public Interval(int start, int end)
        {
            this.start = start;
            this.end = end;
            this.closed = true; // by default, the interval is closed
        }

        // set the flag for closed/open
        public void setClosed(boolean closed)
        {
            this.closed = closed;
        }

    }

    public static int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,Comparator.comparingInt((int[] a)->a[0]).thenComparing((int[] a)->a[1]));
        int count=0;
        int[] prev = intervals[0];
        for(int i=1;i<intervals.length;i++){
            if(prev[1]<=intervals[i][0]){
                prev = intervals[i];
            }else{
                count++;
            }
        }
        return count;
    }

}
