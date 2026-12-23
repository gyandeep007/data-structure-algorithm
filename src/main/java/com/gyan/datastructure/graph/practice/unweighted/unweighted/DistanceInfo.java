package com.gyan.datastructure.graph.practice.unweighted.unweighted;

public class DistanceInfo {
    char lastVertex;
    int distance;

    public DistanceInfo(int distance,char lastVertex){
        this.lastVertex=lastVertex;
        this.distance=distance;
    }
    public DistanceInfo(){
       this(-1,' ');
    }
}
