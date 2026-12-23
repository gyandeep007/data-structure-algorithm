package com.gyan.datastructure.graph.generic;

import java.util.*;
import java.util.stream.Collectors;

public class WeightedNode {
    private int vertexNumber;
    //Set<AdjacentVertex> adjacentVertices = new HashSet<>();
    Map<Integer,Integer> adjacentVertices = new HashMap<>();
    public WeightedNode(int vertexNumber) {
        this.vertexNumber = vertexNumber;
    }

    public int getVertexNumber() {
        return vertexNumber;
    }

    public void addEdge(int adjacentVertex,int weight){
        adjacentVertices.put(adjacentVertex,weight);
    }

    public List<Integer> getAdjacentVertices(){
        List<Integer> sortedList  = new ArrayList<>(adjacentVertices.keySet());

        Collections.sort(sortedList);
        return sortedList;
    }

    public int getWeight(int destination){
        if(!adjacentVertices.containsKey(destination))
            return 0;
        return adjacentVertices.get(destination);
    }

    public Map<Integer,Integer> getAdjacentVerticesWithWeight(){
        return adjacentVertices.entrySet().
                         stream().
                         sorted(Map.Entry.comparingByKey()).
                          collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(oldValue,newValue)->oldValue,LinkedHashMap::new));

    }
}
