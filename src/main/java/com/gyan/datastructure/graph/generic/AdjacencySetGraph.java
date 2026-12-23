package com.gyan.datastructure.graph.generic;




import java.util.ArrayList;
import java.util.List;


public class AdjacencySetGraph implements Graph {

    List<Node> vertices;
    GraphType graphType;
    private int numOfVertices;

    public AdjacencySetGraph(GraphType graphType, int numOfVertices) {
        this.graphType = graphType;
        this.numOfVertices = numOfVertices;
        this.vertices = new ArrayList<>(numOfVertices);
        for (int i = 0; i <numOfVertices ; i++) {
            vertices.add(new Node(i));
        }
    }

    public AdjacencySetGraph(int numOfVertices) {
        this(GraphType.UNDIRECTED,numOfVertices);
    }

    public int getNumOfVertices(){
        return numOfVertices;
    }

    private List<Integer> getVerticesIndex(){
        List<Integer> vertexNumbers = new ArrayList<>();
        for (Node node:vertices) {
            vertexNumbers.add(node.getVertexNumber());
        }
        return vertexNumbers;
    }
    public List<Character> getVertices(){
        List<Character> vertices = new ArrayList<>();
        for (int i :getVerticesIndex()) {
            vertices.add(intIndexToCharIndex(i));
        }
        return vertices;
    }
    private static int charIndexToIntIndex(char index){
        index = Character.toLowerCase(index);
        return index - 'a';
    }
    private static  char intIndexToCharIndex(int index){
        return Character.toUpperCase((char)(index+97));
    }
    @Override
    public void addEdge(char source, char destination) {
        int sourceIndex = charIndexToIntIndex(source);
        int destinationIndex = charIndexToIntIndex(destination);
        addEdge(sourceIndex,destinationIndex);
    }
    public void addEdge(int v1, int v2) {
        if(!isValidIndex(v1) || !isValidIndex(v2)){
            throw new IllegalArgumentException("either vertex "+v1+" or vertex "+v2+" is invalid");
        }
        vertices.get(v1).addEdge(v2);
        if(graphType == GraphType.UNDIRECTED){
            vertices.get(v2).addEdge(v1);
        }
    }



    @Override
    public List<Character> getAdjacentVertices(char vertex) {
       int vertexIndex = charIndexToIntIndex(vertex);
        List<Character> adjacentVertices = new ArrayList<>();
     for(int i:getAdjacentVertices(vertexIndex)){
         adjacentVertices.add(intIndexToCharIndex(i));
     }
       return adjacentVertices;
    }


    private List<Integer> getAdjacentVertices(int vertex) {
        if (!isValidIndex(vertex)) {
            throw new IllegalArgumentException("vertex " + vertex + " is invalid");
        }
        return vertices.get(vertex).getAdjacentVertices();
    }

    public boolean isValidVertex(char vertex){
        int vertexIndex = charIndexToIntIndex(vertex);
        return isValidIndex(vertexIndex);
    }

    private boolean isValidIndex(int index){
       return index >= 0 && index < numOfVertices;
    }


    public static void main(String[] args) {
        Graph graph = new AdjacencySetGraph(GraphType.DIRECTED,5);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','D');
        graph.addEdge('C','E');
        graph.addEdge('E','B');
        graph.addEdge('E','D');

        for (int i = 0; i < graph.getNumOfVertices() ; i++) {
            System.out.println("Adjacent Vertices of vertex-"+intIndexToCharIndex(i)+" "+graph.getAdjacentVertices(intIndexToCharIndex(i)));
        }

   }
}
