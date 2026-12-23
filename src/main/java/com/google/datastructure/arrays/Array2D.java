package com.google.datastructure.arrays;

import org.apache.commons.lang3.tuple.Pair;

import java.util.*;

public class Array2D {

    public static void sort2DArray(int[][] matrix){
        for (int i = 0; i < matrix.length ; i++) {
           Arrays.sort(matrix,Comparator.comparingInt(value -> value[2]));
        }
    }

    public static void solve(int[][] intervals){
        List<Pair<Integer,Enum<Event>>> events = new ArrayList<>();
        for(int i=0;i< intervals.length;i++){
            events.add(Pair.of(intervals[i][0],Event.START));
            events.add(Pair.of(intervals[i][1],Event.END));
        }
        Comparator<Pair<Integer,Enum<Event>>> eventsComparator = Comparator.comparingInt((Pair<Integer,Enum<Event>> p)->p.getKey())
                                                                       .thenComparing((Pair<Integer,Enum<Event>> p)->-p.getValue().ordinal());
        System.out.println(events);
        Collections.sort(events,eventsComparator);
        System.out.println(events);
    }

    enum Event{
        START,END
    }
}
