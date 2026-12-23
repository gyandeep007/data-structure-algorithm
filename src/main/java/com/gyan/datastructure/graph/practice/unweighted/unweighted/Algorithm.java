package com.gyan.datastructure.graph.practice.unweighted.unweighted;

import com.gyan.algorithm.graph.shortestpath.DirectedUnweightedGraph;
import com.gyan.datastructure.graph.practice.unweighted.Graph;

import java.util.*;

public class Algorithm {

    public static List<Character> shortestPath(Graph graph, char source,char destination){
        Map<Character,DistanceInfo> distanceTable = buildDistanceTable(graph,source);
        List<Character> result = new ArrayList<>();
        Stack<Character> path = new Stack<>();
        path.push(destination);
        char lastVertex = distanceTable.get(destination).lastVertex;
        while (lastVertex != ' ' && lastVertex != source){
            path.push(lastVertex);
            lastVertex = distanceTable.get(lastVertex).lastVertex;

        }
        if(lastVertex == ' '){
            System.out.println("No path exist from "+source+" to "+destination);
            return null;
        }

        path.push(source);
        while (!path.isEmpty())
            result.add(path.pop());
        return result;
    }

    public static Map<Character,DistanceInfo > buildDistanceTable(Graph graph,char source){
        Map<Character,DistanceInfo> distanceTable = new HashMap<>();
        for (char vertex: graph.getAllVerticesByName()) {
            distanceTable.put(vertex,new DistanceInfo());
        }

        Queue<Character> queue = new LinkedList<>();
        distanceTable.get(source).distance=0;
        distanceTable.get(source).lastVertex=source;
        queue.add(source);
        while (!queue.isEmpty()){
            char currentVertex = queue.poll();
            for (char neighbour:graph.getNeighbours(currentVertex)){
               DistanceInfo neighbourDistanceInfo = distanceTable.get(neighbour);
               if(neighbourDistanceInfo.distance == -1){
                   neighbourDistanceInfo.distance = distanceTable.get(currentVertex).distance+1;
                   neighbourDistanceInfo.lastVertex = currentVertex;
                   if(graph.getNeighbours(neighbour).size() != 0)
                       queue.add(neighbour);
               }
            }
        }

        return distanceTable;
    }

}
