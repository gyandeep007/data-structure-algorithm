package com.gyan.datastructure.graph.v1.weighted;

public class DistanceInfo {
    public int distance;
    public char lastVertex;

    public DistanceInfo(){
        distance = Integer.MAX_VALUE;
        lastVertex = ' ';
    }
}
