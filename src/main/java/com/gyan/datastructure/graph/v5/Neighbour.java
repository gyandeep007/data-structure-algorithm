package com.gyan.datastructure.graph.v5;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Neighbour implements Comparable {
    public int vertex;
    public int weight;

    public Neighbour(int vertex){
        this.vertex=vertex;
        this.weight=1;
    }

    @Override
    public int compareTo(Object o) {
        Neighbour other = (Neighbour) o;
        return this.vertex- other.vertex;
    }
}
