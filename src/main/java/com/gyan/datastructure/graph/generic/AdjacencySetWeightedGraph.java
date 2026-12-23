package com.gyan.datastructure.graph.generic;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class AdjacencySetWeightedGraph implements WeightedGraph{
    private List<WeightedNode> vertices;
    private int numOfVertices;
    GraphType graphType;


    public AdjacencySetWeightedGraph(int numOfVertices,GraphType graphType){
        this.numOfVertices = numOfVertices;
        this.graphType = graphType;
        vertices = new ArrayList<>(numOfVertices);
        for (int i = 0; i <numOfVertices ; i++) {
            vertices.add(new WeightedNode(i));
        }

    }

    public AdjacencySetWeightedGraph(int numOfVertices){
        this(numOfVertices,GraphType.DIRECTED);
    }



    public void addEdge(int source, int destination, int weight) {
        if(!isValidVertex(source) && !isValidVertex(destination)){
            throw new IllegalArgumentException("either vertex-"+source+" or vertex-"+destination+" is invalid");
        }

        vertices.get(source).addEdge(destination,weight);
        if(graphType == GraphType.UNDIRECTED){
            vertices.get(destination).addEdge(source,weight);
        }
    }

    @Override
    public void addEdge(char source, char destination, int weight) {
        int sourceIndex = charIndexToIntIndex(source);
        int destinationIndex = charIndexToIntIndex(destination);
        addEdge(sourceIndex,destinationIndex,weight);
    }

    @Override
    public List<Character> getAdjacentVertices(char currentVertex) {
        int currentVertexIndex = charIndexToIntIndex(currentVertex);
        List<Character> adjacentVertices = new ArrayList<>();
        for(int i : getAdjacentVertices(currentVertexIndex)){
            adjacentVertices.add(intIndexToCharIndex(i));
        }
        return adjacentVertices;
    }
    private List<Integer> getAdjacentVertices(int currentVertexIndex) {
        if(!isValidVertex(currentVertexIndex)){
            throw new IllegalArgumentException("vertex-"+currentVertexIndex+" is not valid");
        }
        return vertices.get(currentVertexIndex).getAdjacentVertices();
    }

    @Override
    public boolean isValidVertex(char vertex) {
        int vertexIndex = charIndexToIntIndex(vertex);
        return isValidVertex(vertexIndex);
    }

    public boolean isValidVertex(int vertex) {
        return vertex >= 0 && vertex < numOfVertices;
    }

    @Override
    public int getNumOfVertices() {
        return numOfVertices;
    }

    @Override
    public List<Character> getVertices() {
        List<Character> verticesCharacter = new ArrayList<>();
        for (int vertex:getVerticesNumeric()){
            verticesCharacter.add(intIndexToCharIndex(vertex));
        }
        return verticesCharacter;
    }

    private List<Integer> getVerticesNumeric(){
        List<Integer> verticesNumeric = new ArrayList<>(numOfVertices);

        for(WeightedNode node:vertices){
            verticesNumeric.add(node.getVertexNumber());
        }
        return verticesNumeric;
    }

    private int charIndexToIntIndex(char vertex){
        vertex = Character.toLowerCase(vertex);
        return vertex-'a';
    }

    private char intIndexToCharIndex(int index){
        return Character.toUpperCase((char)(index+97));
    }

    public void printAdjacentVertices(char currentVertex){
       int  currentVertexIndex = charIndexToIntIndex(currentVertex);
        Map<Integer,Integer> adjacentVerticesWithWeight = printAdjacentVertices(currentVertexIndex);
        Iterator<Map.Entry<Integer, Integer>> iterator = adjacentVerticesWithWeight.entrySet().iterator();
        while (iterator.hasNext()){
            Map.Entry<Integer, Integer> adjacentVertex = iterator.next();
            System.out.println(intIndexToCharIndex(adjacentVertex.getKey())+"-"+adjacentVertex.getValue());
        }
    }

    private Map<Integer,Integer> printAdjacentVertices(int currentVertexIndex){
      if(!isValidVertex(currentVertexIndex)){
          throw new IllegalArgumentException("vertex-"+currentVertexIndex+" is not valid");
      }
        return   vertices.get(currentVertexIndex).getAdjacentVerticesWithWeight();
    }

    public int getEdgeWeight(char source,char destination){
        int sourceIndex = charIndexToIntIndex(source);
        int destinationIndex = charIndexToIntIndex(destination);
        return getEdgeWeight(sourceIndex,destinationIndex);
    }
    public int getEdgeWeight(int sourceIndex,int destinationIndex){
        if(!isValidVertex(sourceIndex) && !isValidVertex(destinationIndex)){
            throw new IllegalArgumentException("either vertex-"+sourceIndex+" or vertex-"+destinationIndex+" is invalid");
        }
      return vertices.get(sourceIndex).getWeight(destinationIndex);
    }
    public static void main(String[] args) {
        AdjacencySetWeightedGraph graph = new AdjacencySetWeightedGraph(5);
        graph.addEdge('A','B',2);
        graph.addEdge('A','C',3);
        graph.addEdge('B','D',2);
        graph.addEdge('C','E',6);
        graph.addEdge('E','B',5);
        graph.addEdge('E','D',4);
         char source = 'B';
         char destination = 'E';
        System.out.println(graph.getEdgeWeight(source,destination));
    }
}
