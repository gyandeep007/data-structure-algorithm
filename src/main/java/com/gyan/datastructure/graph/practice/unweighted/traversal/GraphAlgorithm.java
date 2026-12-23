package com.gyan.datastructure.graph.practice.unweighted.traversal;

import com.gyan.datastructure.graph.practice.unweighted.Graph;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class GraphAlgorithm {
    public static int inDegree(Graph graph,char vertex){
        int count=0;
        for (char eachVertex:graph.getAllVerticesByName())
            if(graph.getNeighbours(eachVertex).contains(vertex))
                count++;

        return count;
    }

    public static void topologicalSort(Graph graph){
        Map<Character,Integer> inDegreeMap = new HashMap<>();
        char source=' ';
        Queue<Character> queue = new LinkedList<>();
        for (char eachVertex: graph.getAllVerticesByName()){
            int inDegree = inDegree(graph,eachVertex);
            inDegreeMap.put(eachVertex,inDegree);
            if(inDegree==0) {
                source = eachVertex;
                queue.add(eachVertex);
            }
        }
        if(source==' '){
            System.out.println("No vertex having in degree 0");
            return;
        }
        while (!queue.isEmpty()){
            char current = queue.poll();
            System.out.println(current);
            for (char eachVertex:graph.getAllVerticesByName()){
                int currentInDegreeCount = inDegreeMap.get(eachVertex);
                currentInDegreeCount = currentInDegreeCount-1;
                if(currentInDegreeCount == 0)
                    queue.add(eachVertex);
                inDegreeMap.put(eachVertex,currentInDegreeCount);
            }
        }


    }
}
