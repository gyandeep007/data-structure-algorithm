package com.gyan.datastructure.graph.v3.impl;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Edge {
    public int vertex;
    public int neighbour;
    public int weight;

    public Edge(int vertex,int neighbour){
        this(vertex,neighbour,0);
    }
}
