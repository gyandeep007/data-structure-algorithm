package com.gyan.util;



import org.apache.commons.lang3.tuple.Pair;

import java.util.*;

public class ServerSolution {
    static PriorityQueue<Pair<Integer,Integer>> pq = new PriorityQueue<>(Comparator.comparingInt(pair-> -pair.getKey()));
    static int[] capacities = {30,50,20};
    static Map<Integer, List<Integer>> result= new HashMap<>();
    public static void initializeServer(){
        for (int i = 0; i <capacities.length ; i++) {
            pq.add(Pair.of(capacities[i],i));
        }
    }

    public static void processResult(int requestId){
        Pair<Integer,Integer> current = pq.poll();
        result.putIfAbsent(current.getValue(), new ArrayList<>());
        result.get(current.getValue()).add(requestId);
        int updatedCapacity=current.getKey()-10;
        if(updatedCapacity>0)
            pq.add(Pair.of(updatedCapacity, current.getRight()));
    }

    public static void main(String args[]){
        int numberOfRequest=100;
        for (int i=1;i<=numberOfRequest;i++){
            if(pq.isEmpty()){
                initializeServer();
            }
            processResult(i);
        }
        for (int i = 0; i < capacities.length ; i++) {
            System.out.println(i+"-->"+result.get(i).size());
        }
    }

}
