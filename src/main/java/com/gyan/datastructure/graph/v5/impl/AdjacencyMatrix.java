package com.gyan.datastructure.graph.v5.impl;


import com.gyan.datastructure.graph.v5.Graph;
import com.gyan.datastructure.graph.v5.GraphType;
import com.gyan.datastructure.graph.v5.Neighbour;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AdjacencyMatrix implements Graph {
    GraphType graphType;
    private int[][] graph;
    private int vertexCount;

    public AdjacencyMatrix(int vertexCount,GraphType graphType){
        this.vertexCount=vertexCount;
        graph=new int[vertexCount][vertexCount];
        this.graphType=graphType;
    }

    public AdjacencyMatrix(int vertexCount){
        this(vertexCount,GraphType.UNDIRECTED);
    }


    @Override
    public List<Integer> getVertices() {
        return  IntStream.range(0,vertexCount).boxed().collect(Collectors.toList());
    }

    @Override
    public List<Neighbour> getNeighbours(int src) {
        validVertex(src);
        List<Neighbour> neighbours = new ArrayList<>();
        for (int i=0;i<vertexCount;i++){
            if(graph[src][i]!=0){
                neighbours.add(new Neighbour(i,graph[src][i]));
            }
        }
        return neighbours;
    }

    @Override
    public void addEdge(int vertex,int neighbour, int weight) {
      validVertex(vertex);
      validVertex(neighbour);

      graph[vertex][neighbour] = weight;
      if(graphType == GraphType.UNDIRECTED){
          graph[neighbour][vertex] = weight;
      }

    }

    private void validVertex(int vertex){
        if(vertex<0 || vertex>=vertexCount)
            throw new IllegalArgumentException("vertex is not valid:"+vertex+" size:"+vertexCount);
    }
}
