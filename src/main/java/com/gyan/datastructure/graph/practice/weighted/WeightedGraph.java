package com.gyan.datastructure.graph.practice.weighted;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WeightedGraph implements Graph{

    List<Node> vertices;
    int n;
    GraphType graphType;

    public WeightedGraph(int n,GraphType graphType){
        this.n=n;
        this.graphType=graphType;
        vertices = new ArrayList<>();
        for (int i = 0; i <n ; i++) {
            vertices.add(new Node(i));
        }
    }

    @Override
    public void addEdge(int v1, int v2, int weight) {

        vertices.get(v1).addEdge(v2,weight);
        if(graphType == GraphType.UNDIRECTED)
            vertices.get(v2).addEdge(v1,weight);
    }

    @Override
    public List<Integer> getNeighbours(int v) {
        return vertices.get(v).getNeighbours();
    }

    @Override
    public List<Integer> getAllVertices() {
        return vertices.stream().map(vertex->vertex.getVertex()).collect(Collectors.toList());
    }

    static class Node{
        int vertex;
        Map<Integer,Integer> weightMatrix = new HashMap<>();

        public Node(int v){
            this.vertex = v;
        }

        public List<Integer> getNeighbours(){
           return weightMatrix.keySet().stream().collect(Collectors.toList());
        }
        public int getWeightByNeighbour(int neighbour){
            return weightMatrix.get(neighbour);
        }

        public void addEdge(int neighbour,int weight){
            weightMatrix.put(neighbour,weight);
        }

        public int getVertex() {
            return vertex;
        }
    }
}
