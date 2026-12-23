package com.gyan.datastructure.graph.v1;

import java.util.ArrayList;
import java.util.List;

public class AdjacencyMatrix implements Graph{
    int[][] adjacencyMatrix ;
    GraphType graphType ;
    int numberOfVertices;
    public AdjacencyMatrix(int numberOfVertices){
       this(numberOfVertices,GraphType.UNDIRECTED);
    }
    public AdjacencyMatrix(int numberOfVertices,GraphType graphType){
        adjacencyMatrix = new int[numberOfVertices][numberOfVertices];
        this.numberOfVertices = numberOfVertices;
        this.graphType = graphType;
    }
    @Override
    public void addEdge(int v1, int v2) {
        if(isValidVertex(v1) && isValidVertex(v2)) {
            adjacencyMatrix[v1][v2] = 1;
           if(graphType == GraphType.UNDIRECTED){
               adjacencyMatrix[v2][v1] = 1;
           }
        }

    }



    @Override
    public List<Integer> getNeighbours(int v) {
        if(isValidVertex(v)){
            List<Integer> neighbours = new ArrayList<>();
            for (int i = 0; i <numberOfVertices ; i++) {
                if(adjacencyMatrix[v][i] == 1) {
                    neighbours.add(i);
                }
            }
            return neighbours;
        }
        return null;
    }

    @Override
    public List<Integer> getAllVertex() {
        List<Integer> vertices = new ArrayList<>();
        for (int i = 0; i <numberOfVertices ; i++) {
            vertices.add(i);
        }
        return vertices;
    }

    private boolean isValidVertex(int v){
        if(v <0 || v >= numberOfVertices)
            throw new IllegalArgumentException("vertex is not valid : "+v);
        return true;
    }
}
