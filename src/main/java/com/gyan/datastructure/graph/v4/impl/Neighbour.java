package com.gyan.datastructure.graph.v4.impl;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Neighbour {
    public int source;
    public int destination;
    public int weight;

    public Neighbour(int source, int destination){
        this(source, destination,0);
    }
}
