package com.gyan.datastructure.graph.v1;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Edge{
    int source;
    int destination;

    public Edge(int source, int destination) {
        this.source = source;
        this.destination = destination;
    }
}
