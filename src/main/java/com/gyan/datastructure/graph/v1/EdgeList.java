package com.gyan.datastructure.graph.v1;


import java.util.*;

public class EdgeList implements Graph{
    private List<Edge> edges;
   private GraphType graphType;

    public EdgeList( com.gyan.datastructure.graph.v1.Graph.GraphType graphType) {
        this.edges = new ArrayList<>();
        this.graphType = graphType;
    }
    public EdgeList() {
       this(GraphType.UNDIRECTED);
    }

    @Override
    public void addEdge(int v1, int v2) {
        edges.add(new Edge(v1,v2));
        if (graphType == GraphType.UNDIRECTED){
            edges.add(new Edge(v2,v1));
        }
    }

    @Override
    public List<Integer> getNeighbours(int v) {
        List<Integer> neighbours = new ArrayList<>();
        for (Edge edge:edges) {
            if(edge.source == v)
                neighbours.add(edge.destination);
        }
        Collections.sort(neighbours);
        return neighbours;
    }

    @Override
    public List<Integer> getAllVertex() {
        Set<Integer> vertices = new  HashSet<>();
        for (Edge edge:edges) {
            vertices.add(edge.source);
            vertices.add(edge.destination);
        }
        List<Integer> vertexList = new ArrayList<>(vertices);

        Collections.sort(vertexList);
        return vertexList;
    }

    @Override
     public List<Edge> getAllEdges() {
        return edges;
    }


}
