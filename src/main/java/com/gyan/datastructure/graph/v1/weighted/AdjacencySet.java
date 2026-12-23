package com.gyan.datastructure.graph.v1.weighted;

import java.util.ArrayList;
import java.util.List;

public class AdjacencySet implements Graph{
    List<Vertex> vertices;
    int numberOfVertices;
    GraphType graphType;

    public AdjacencySet(int numberOfVertices){
        this(numberOfVertices,GraphType.UNDIRECTED);
    }

    public AdjacencySet(int numberOfVertices,GraphType graphType){
        this.numberOfVertices = numberOfVertices;
        this.graphType = graphType;
        vertices = new ArrayList<>(numberOfVertices);
        for (int i = 0; i <numberOfVertices ; i++) {
            vertices.add(new Vertex(i));
        }
    }
    @Override
    public void addEdge(int source, int destination, int weight) {
        checkValidIndex(source);
        checkValidIndex(destination);
        vertices.get(source).addNeighbour(destination,weight);
        if(graphType == GraphType.UNDIRECTED)
            vertices.get(destination).addNeighbour(source,weight);
    }

    @Override
    public List<Integer> getNeighbours(int currentVertex) {
      checkValidIndex(currentVertex);
      return vertices.get(currentVertex).getNeighbours();
    }

    @Override
    public List<Integer> getAllVertex() {
        List<Integer> vertices = new ArrayList<>();
        for (int i = 0; i <numberOfVertices ; i++) {
            vertices.add(i);
        }
        return vertices;
    }

    @Override
    public int getEdgeWeight(int source, int destination) {
        checkValidIndex(source);
        checkValidIndex(destination);
        return vertices.get(source).getNeighbourWeight(destination);

    }

    private boolean isValidVertex(int vertex){
         return vertex >=0 && vertex < numberOfVertices;
    }

    public void checkValidIndex(int vertex){
        if(!isValidVertex(vertex))
            throw new IllegalArgumentException("not a valid vertex : "+vertex);
    }
}
