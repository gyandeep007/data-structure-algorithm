package com.gyan.datastructure.graph.practice.unweighted;





import java.util.*;
import java.util.stream.Collectors;

public class AdjacencySet implements Graph {
    private List<Node> vertexList;
    private GraphType graphType;

    public AdjacencySet(int vertices,GraphType graphType){
        this.graphType = graphType;
        vertexList = new ArrayList(vertices);
        for (int i = 0; i <vertices ; i++) {
          //  vertexList.add(new Node(i));
            vertexList.add(new Node(i));
        }
    }
    @Override
    public void addEdge(int v1, int v2) {
        if(!validVertex(v1) || !validVertex(v2)){
            System.out.println("either index "+v1+" or index "+v2+ "is invalid");
            return;
        }

        vertexList.get(v1).addNeighbour(v2);
        if(graphType == GraphType.UNDIRECTED)
            vertexList.get(v2).addNeighbour(v1);

    }

    @Override
    public List<Integer> getNeighbours(int v) {
        return vertexList.get(v).getNeighbours();
    }

    @Override
    public List<Integer> getAllVertices() {
        return vertexList.stream().map(node -> node.getVertex()).collect(Collectors.toList());
    }

    public boolean validVertex(int v){
        return v >= 0 && v<vertexList.size();
    }

}
