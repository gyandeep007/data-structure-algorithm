package com.gyan.datastructure.graph.generic;


import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AdjacencyMatrixGraph implements Graph {

    private int[][] adjacencyMatrix;
    int numOfVertices;
    GraphType graphType;

    public AdjacencyMatrixGraph(int numOfVertices, GraphType graphType) {
        adjacencyMatrix = new int[numOfVertices][numOfVertices];
        this.numOfVertices = numOfVertices;
        this.graphType = graphType;
    }

    public AdjacencyMatrixGraph(int numOfVertices) {
        this(numOfVertices, GraphType.UNDIRECTED);
    }


    @Override
    public void addEdge(char source, char destination) {
        int sourceIndex = charIndexToIntIndex(source);
        int destinationIndex = charIndexToIntIndex(destination);
       addEdge(sourceIndex,destinationIndex);
    }
    @Override
    public List<Character> getAdjacentVertices(char currentVertex) {
        int indexCurrentVertex = charIndexToIntIndex(currentVertex);
        List<Character> adjacentVertices = new ArrayList<>();
        for(int i:getAdjacentVertices(indexCurrentVertex)){
            adjacentVertices.add(intIndexToCharIndex(i));
        }
        return adjacentVertices;
    }

    @Override
    public boolean isValidVertex(char vertex) {
        int vertexIndex = charIndexToIntIndex(vertex);
        return isValidIndex(vertexIndex);
    }

    @Override
    public int getNumOfVertices() {
        return numOfVertices;
    }

    private List<Integer> getAdjacentVertices(int currentVertexIndex){

        if(!isValidIndex(currentVertexIndex)){
            throw new IllegalArgumentException("vertex-"+currentVertexIndex+"is not valid");
        }

        List<Integer> adjacentVertices = new ArrayList<>();
        for (int i = 0; i < adjacencyMatrix.length ; i++) {
            if(adjacencyMatrix[currentVertexIndex][i] == 1){
                adjacentVertices.add(i);
            }
        }
        return adjacentVertices;
    }
    public List<Character> getVertices(){
        List<Character> vertices = new ArrayList<>();
        for (int i:getVerticesNumeric()){
            vertices.add(intIndexToCharIndex(i));
        }
        return vertices;
    }

    public List<Integer> getVerticesNumeric(){
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i <adjacencyMatrix.length ; i++) {
            list.add(i);
        }
        return list;
    }
    private void addEdge(int source,int destination){
        if(!isValidIndex(source) && !isValidIndex(destination)){
            throw  new IllegalArgumentException("either source vertex-"+source+" or destination vertex-"+destination+" is not valid");

        }
        adjacencyMatrix[source][destination]=1;
        if(graphType == GraphType.UNDIRECTED){
            adjacencyMatrix[destination][source] =1;
        }
    }

    private int charIndexToIntIndex(char index){
        index = Character.toLowerCase(index);
        return index - 'a';
    }
    private char intIndexToCharIndex(int index){
        return Character.toUpperCase((char)(index+97));
    }

    private boolean isValidIndex(int vertex){
        return vertex >= 0 && vertex < numOfVertices;
    }

    public void print(){
        for (int i = 0; i < adjacencyMatrix.length ; i++) {
            System.out.print("\t\t\t"+(intIndexToCharIndex(i)));
        }
        System.out.println();
        for (int i = 0; i < adjacencyMatrix.length ; i++) {
            System.out.print("vertex-"+(intIndexToCharIndex(i))+"\t");

            for (int j = 0; j <adjacencyMatrix[i].length ; j++) {
                System.out.print(adjacencyMatrix[i][j]+"\t\t\t");
            }
            System.out.println();
            System.out.println();
        }
    }

    public void printAdjacencyVertices(char vertex){
        System.out.println("Adjacent vertices of vertex-"+vertex+" "+getAdjacentVertices(vertex));
    }


    public static void main(String[] args) {
        AdjacencyMatrixGraph graph = new AdjacencyMatrixGraph(5, GraphType.DIRECTED);

        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','D');
        graph.addEdge('C','E');
        graph.addEdge('E','B');
        graph.addEdge('E','D');

        graph.printAdjacencyVertices('A');
        graph.printAdjacencyVertices('B');
        graph.printAdjacencyVertices('C');
        graph.printAdjacencyVertices('D');
        graph.printAdjacencyVertices('E');
    }

}
