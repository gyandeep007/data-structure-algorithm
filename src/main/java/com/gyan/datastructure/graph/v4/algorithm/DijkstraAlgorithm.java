package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v4.Graph;
import com.gyan.datastructure.graph.v4.impl.Neighbour;
import com.gyan.util.Utility;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class DijkstraAlgorithm {

    public static void solve(Graph graph,int source){
        int n=graph.size();
        int[] distance = new int[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];
        Arrays.fill(distance,Integer.MAX_VALUE);
        PriorityQueue<DistanceInfo> pq = new PriorityQueue<>(Comparator.comparingInt(d1->d1.distance));
        distance[source] = 0;
        parent[source] = source;
      //  visited[source]=true;
        pq.add(DistanceInfo.of(source,0));
        while (!pq.isEmpty()){
            DistanceInfo current = pq.poll();
            visited[current.vertex]=true;
            for (Neighbour neighbour:graph.getNeighbours(current.vertex)) {
              //  if (!visited[neighbour.destination]) {
                    int newDistance = distance[current.vertex] + neighbour.weight;
                    if (newDistance < distance[neighbour.destination]) {
                        distance[neighbour.destination] = newDistance;
                        parent[neighbour.destination] = current.vertex;
                        pq.add(DistanceInfo.of(neighbour.destination, newDistance));
                    }
                }
          //  }
        }
        System.out.println("distance info");
        Utility.printArray(distance);
        System.out.println("parent info");
        Utility.printArray(parent);
    }

    static class DistanceInfo{
        int vertex;
        int distance;

        public DistanceInfo(int vertex,int distance){
            this.distance=distance;
            this.vertex=vertex;
        }

        static DistanceInfo of(int vertex,int distance){
            return  new DistanceInfo(vertex,distance);
        }
    }
}
