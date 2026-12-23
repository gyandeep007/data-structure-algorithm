package com.gyan.datastructure.graph.v1.unweighted;

import com.gyan.datastructure.graph.v1.Graph;

import java.util.*;

public class Algorithm {

    // find shortest path in unweighted graph
    //choose any vertex as source and specific destination
    // find the shortest path from source to destination
    public static Map<Character,DistanceInfo> buildDistanceTable(Graph graph,char source,char destination){
        Map<Character,DistanceInfo> distanceTable = new HashMap<>();
        for (char vertex: graph.getVertices()) {
            distanceTable.put(vertex,new DistanceInfo());
        }

        Queue<Character> queue = new ArrayDeque<>();
        queue.add(source);
        distanceTable.get(source).distance=0;
        distanceTable.get(source).lastVertex=source;

        while (!queue.isEmpty()){
            char current = queue.poll();
            for (char neighbour: graph.getNeighbours(current)  ) {
                DistanceInfo distanceInfo = distanceTable.get(neighbour);
                if(distanceInfo.distance == -1){
                   distanceInfo.distance = distanceTable.get(current).distance+1;
                   distanceInfo.lastVertex = current;
                   distanceTable.put(neighbour,distanceInfo);
                   if(!graph.getNeighbours(neighbour).isEmpty()){
                       queue.add(neighbour);
                   }
                }
            }
        }
        return distanceTable;
    }

    public static void solve1(Graph graph,char source,char destination){
        Stack<Character> stack = new Stack<>();
        stack.push(destination);
        Map<Character,DistanceInfo> distanceTable = buildDistanceTable(graph,source,destination);
        char current = distanceTable.get(destination).lastVertex;
        while (current != source){
            stack.push(current);
            current = distanceTable.get(current).lastVertex;
        }
        System.out.println("Printing shortest path:");
        System.out.print(source);
        while (!stack.isEmpty()){
            System.out.print(stack.pop());
        }
    }
}
