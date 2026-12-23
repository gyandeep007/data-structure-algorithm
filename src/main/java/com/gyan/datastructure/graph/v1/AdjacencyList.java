package com.gyan.datastructure.graph.v1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


public class AdjacencyList implements Graph{
    private List<List> vertices;
    int vertexCount;
    private GraphType graphType;
    public AdjacencyList(int vertexCount,GraphType graphType){
        this.graphType = graphType;
        this.vertexCount = vertexCount;
        vertices = new ArrayList<>();
        for (int i = 0; i <vertexCount ; i++) {
            vertices.add(new ArrayList());
        }
    }
    public AdjacencyList(int vertexCount){
      this(vertexCount,GraphType.UNDIRECTED);
    }

    @Override
    public void addEdge(int v1, int v2) {
        vertices.get(v1).add(v2);
        if(graphType == GraphType.UNDIRECTED)
            vertices.get(v2).add(v1);
    }

    @Override
    public List<Integer> getNeighbours(int v) {
        List<Integer> neighbours = vertices.get(v);
        Collections.sort(neighbours);
        return neighbours;

    }

    @Override
    public List<Integer> getAllVertex() {
      return  IntStream.range(0,vertexCount).boxed().collect(Collectors.toList());

    }
}
