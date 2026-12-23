package com.grokking.heap;



import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

import java.lang.reflect.Array;
import java.util.*;

public class Problem {

    public static int minimumMachines(int[][] tasks) {
        PriorityQueue<Event> pq = new PriorityQueue<>(Comparator.comparingInt((Event e)->e.val)
         .thenComparing((Event e)->e.state == State.START?1:-1));
        for (int[] task:tasks){
            pq.add(Event.of(task[0],State.START));
            pq.add(Event.of(task[1],State.END));
        }

        int currentMachine=0;
        int maxMachine=Integer.MIN_VALUE;
        while (!pq.isEmpty()){
            Event current=pq.poll();
            if(current.state == State.START){
                currentMachine++;
            }else{
                currentMachine--;
            }
            maxMachine = Math.max(currentMachine,maxMachine);
        }
        return maxMachine;
    }

    static class Event{
        int val;
        State state;

        public Event(int val,State state){
            this.val=val;
            this.state=state;
        }

        public static Event of(int val,State state){
            return new Event(val,state);
        }
    }

    static enum State{
        START,END
    }

    public static int minimumMachinesV1(int[][] tasks) {
        Arrays.sort(tasks,Comparator.comparingInt( t->t[0]));
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int[] task:tasks){
            if(!pq.isEmpty() && task[0]>=pq.peek()){

                pq.poll();
            }
            pq.add(task[1]);
        }
        return pq.size();

    }

    public static int mostBooked(int[][] meetings, int rooms) {
        PriorityQueue<Pair<Integer,Integer>> pq = new PriorityQueue<>(Comparator.comparingInt(Pair::getKey));
        int room=0;
        Map<Integer,Integer> map = new HashMap<>();

        Arrays.sort(meetings,Comparator.comparingInt(a->a[0]));
        for (int[] meeting:meetings){
            if(!pq.isEmpty() && meeting[0]>=pq.peek().getKey()){
                Pair<Integer,Integer> existing = pq.poll();
                pq.add(new ImmutablePair<>(meeting[1],existing.getValue()));
            }else{
                pq.add(new ImmutablePair<>(meeting[1],room++));
            }
            map.put(room,map.getOrDefault(room,0)+1);
        }
       return pq.peek().getValue();
    }
}
