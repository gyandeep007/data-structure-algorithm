package com.neetcode;

import java.util.Comparator;
import java.util.PriorityQueue;

public class LaptopRentals {

    //bruteforce
    public static int solve(int[][] intervals){
        int maxOverlap=1;
        for (int i=0;i<intervals.length;i++){
            int currentOverlap=0;
            for (int j=i+1;j<intervals.length;j++){
                if(isOverlap(intervals[i],intervals[j])){
                    currentOverlap++;
                }
            }
            maxOverlap=Math.max(maxOverlap,currentOverlap);
        }
        return maxOverlap;
    }

    public static boolean isOverlap(int[] firstInterval,int[] secondInterval){
        return inBetween(firstInterval[0],secondInterval)||inBetween(firstInterval[1],secondInterval)
                ||inBetween(secondInterval[0],firstInterval)||inBetween(secondInterval[1],firstInterval);
    }

    public static boolean inBetween(int val,int[] interval){
        return val>=interval[0] && val<=interval[1];
    }

    //efficient approach
    enum Event{
        START,END
    }
    static class Events{
        int val;
        Event event;

        public Events(int val, Event event) {
            this.val = val;
            this.event = event;
        }
        static Events of(int val,Event event){
            return new Events(val,event);
        }
    }
    public static int solve1(int[][] intervals){
        PriorityQueue<Events> pq = new PriorityQueue<>(Comparator.comparingInt(e->e.val));
        for (int i=0;i<intervals.length;i++){
            pq.add(Events.of(intervals[i][0],Event.START));
            pq.add(Events.of(intervals[i][1],Event.END));
        }
        int maxLaptop = Integer.MIN_VALUE;
        int currentLaptop=0;
        while (!pq.isEmpty()){
            Events current = pq.poll();
            if(current.event==Event.START){
                currentLaptop++;
            }else {
                currentLaptop--;
            }
            maxLaptop=Math.max(maxLaptop,currentLaptop);
        }
        return maxLaptop;
    }
}
