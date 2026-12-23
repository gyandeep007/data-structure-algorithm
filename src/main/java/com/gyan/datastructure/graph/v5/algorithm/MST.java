package com.gyan.datastructure.graph.v5.algorithm;

import com.gyan.datastructure.graph.v5.Graph;
import com.gyan.datastructure.graph.v5.Neighbour;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

import java.util.Comparator;
import java.util.PriorityQueue;

public class MST {

    //prims algorithm
    public static int solve1(Graph graph){
        PriorityQueue<Pair<Integer,Integer>> pq = new PriorityQueue<>(Comparator.comparingInt(Pair::getKey));

        int n = graph.getVertices().size();
        int count=0;
        int cost=0;
        boolean[] visited = new boolean[n];
        pq.add(new ImmutablePair<>(4,0));
        while (!pq.isEmpty()){
            Pair<Integer,Integer> current = pq.poll();
            visited[current.getKey()]=true;
            cost+= current.getValue();
            count++;
            if(count==n)
                return cost;
            for (Neighbour neighbour:graph.getNeighbours(current.getKey())){
                if(!visited[neighbour.getVertex()]){
                    pq.add(new ImmutablePair<>(neighbour.getVertex(), neighbour.getWeight()));
                }
            }
        }
        return cost;
    }
}
