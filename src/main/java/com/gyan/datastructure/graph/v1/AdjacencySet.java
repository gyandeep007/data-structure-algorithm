package com.gyan.datastructure.graph.v1;

import java.util.*;
import java.util.stream.Collectors;

public class AdjacencySet implements Graph {
    private List<Vertex> vertices;
    int numberOfVertices;
    GraphType graphType;

    public AdjacencySet(int numberOfVertices, GraphType graphType) {
        this.numberOfVertices = numberOfVertices;
        this.graphType = graphType;
        vertices = new ArrayList<>(numberOfVertices);
        for (int i = 0; i < numberOfVertices; i++) {
            vertices.add(new Vertex(i));
        }
    }

    public AdjacencySet(int numberOfVertices) {
        this(numberOfVertices, GraphType.UNDIRECTED);
    }

    @Override
    public void addEdge(int v1, int v2) {
        if (isValidVertex(v1) && isValidVertex(v2)) {
            vertices.get(v1).addNeighbour(v2);
            if (graphType == GraphType.UNDIRECTED)
                vertices.get(v2).addNeighbour(v1);
        }
    }

    @Override
    public List<Integer> getNeighbours(int v) {

        if (isValidVertex(v))
            return vertices.get(v).getNeighbours();
        return null;
    }

    @Override
    public List<Integer> getAllVertex() {
        List<Integer> vertices = new ArrayList<>();
        for (int i = 0; i < numberOfVertices; i++) {
            vertices.add(i);
        }
        return vertices;
    }

    private boolean isValidVertex(int v) {
        if (v < 0 || v >= numberOfVertices)
            throw new IllegalArgumentException("vertex is not valid : " + v);
        return true;
    }

    static class Vertex {
        int vertex;
        Set<Integer> neighbours = new HashSet<>();

        public Vertex(int i) {
            this.vertex = i;
        }

        void addNeighbour(int neighbour) {
            neighbours.add(neighbour);
        }

        List<Integer> getNeighbours() {
            List<Integer> list = neighbours.stream().collect(Collectors.toList());
            Collections.sort(list);
            return list;
        }
    }
}
