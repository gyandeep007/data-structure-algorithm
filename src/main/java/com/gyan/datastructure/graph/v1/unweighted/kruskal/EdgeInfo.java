package com.gyan.datastructure.graph.v1.unweighted.kruskal;

public class EdgeInfo implements Comparable<EdgeInfo>{
    public int source;
    public int destination;
    public int weight;

    public EdgeInfo(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    @Override
    public int compareTo(EdgeInfo other) {
        return this.weight - other.weight;
    }
}
