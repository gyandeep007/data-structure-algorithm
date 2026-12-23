package com.gyan.datastructure.graph.v2.weighted.impl;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Edge {
    int source;
    int destination;
    int weight;
}
