package com.gyan.algorithm.graph;



import com.gyan.datastructure.graph.generic.Graph;

import java.util.*;

public class GraphUtil {
        public static int inDegree(Graph graph, char vertex) {
           if(!graph.isValidVertex(vertex)){
               throw new IllegalArgumentException("vertex-"+vertex+" is not valid");
           }
           int vertexIndex = GraphUtil.charIndexToIntIndex(vertex);
           return inDegree(graph,vertexIndex);
        }
        public static int inDegree(Graph graph, int vertex){

        int count = 0;
        List<Character> vertices = graph.getVertices();
        for (char current:vertices ){
            if(graph.getAdjacentVertices(current).contains(intIndexToCharIndex(vertex))){
                count++;
            }
        }
        return count;
    }


    public static void printSourceToDestination(Graph graph, char source, char destination, Set<Character> output){

        if(source == destination){

            System.out.println(output+","+destination);
            output.clear();
            return;
        }

        output.add(source);
        for (char adjacentVertex: graph.getAdjacentVertices(source)) {
            printSourceToDestination(graph,adjacentVertex,destination,output);
        }
    }
    public static int charIndexToIntIndex(char index){
        index = Character.toLowerCase(index);
        return index - 'a';
    }
    public static char intIndexToCharIndex(int index){
        return Character.toUpperCase((char)(index+97));
    }

    public static void main(String[] args) {

    }
}
