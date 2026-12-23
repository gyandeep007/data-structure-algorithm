package com.gyan.datastructure.graph.practice.unweighted;

import com.gyan.datastructure.graph.practice.unweighted.Graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AdjacencyMatrix implements Graph {
    private int[][] matrices ;
    //number of vertices
    private int n;
    private GraphType graphType;

    public AdjacencyMatrix(int n, GraphType graphType) {
        this.n = n;
        this.graphType = graphType;
        matrices = new int[n][n];

    }

    @Override
    public void addEdge(int v1, int v2) {
      if(!isValidVertex(v1) || !isValidVertex(v2)){
          System.out.println("either index "+v1+" or index "+v2+ "is invalid");
          return;
      }
          matrices[v1][v2]=1;
      if(graphType == GraphType.UNDIRECTED){
          matrices[v2][v1] = 1;
      }
    }

    @Override
    public List<Integer> getNeighbours(int v) {
        if(!isValidVertex(v))
            return null;
        List<Integer> adjacentVertices = new ArrayList<>();
        for (int i = 0; i <n ; i++) {
            if(matrices[v][i] == 1)
              adjacentVertices.add(i);
        }
        Collections.sort(adjacentVertices);
        return adjacentVertices;
    }

    @Override
    public List<Integer> getAllVertices() {
        List<Integer> vertices = new ArrayList<>();
        for (int i = 0; i <n ; i++) {
            vertices.add(i);
        }
        return vertices;
    }

    public boolean isValidVertex(int v){
        return v>=0 && v<n;
    }
}
