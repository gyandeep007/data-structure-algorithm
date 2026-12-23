package com.gyan.algorithm.graph.sorting;


import com.gyan.algorithm.graph.GraphUtil;
import com.gyan.datastructure.graph.generic.AdjacencySetGraph;
import com.gyan.datastructure.graph.generic.Graph;
import com.gyan.datastructure.graph.practice.unweighted.AdjacencySet;

import javax.management.Query;
import java.util.*;

public class TopologicalSort {


     public static Map<Character,Integer>  buildInDegreeMap(Graph graph){
         Map<Character,Integer> map = new HashMap<>();
         for (char eachVertex: graph.getVertices()){
             map.put(eachVertex, GraphUtil.inDegree(graph,eachVertex));
         }
         return map;
     }

     public static List<Character> topologicalSort(Graph graph){
         Map<Character,Integer> maps = new HashMap<>();
         List<Character> sortedList  = new ArrayList<>();
         Queue<Character> queue      = new ArrayDeque<>();

         for (char eachVertex: graph.getVertices()) {
             int inDegree = GraphUtil.inDegree(graph,eachVertex);
             maps.put(eachVertex,inDegree);
             if(inDegree == 0){
                 queue.add(eachVertex);
             }
         }


         while (!queue.isEmpty()){
           char currentVertex = queue.remove();
           sortedList.add(currentVertex);
           for (char adjacentVertex : graph.getAdjacentVertices(currentVertex)){
               int updatedInDegree  = maps.get(adjacentVertex)-1;
               maps.put(adjacentVertex,updatedInDegree);
               if(updatedInDegree == 0){
                   queue.add(adjacentVertex);
               }
           }

           }
         if(sortedList.size() != graph.getNumOfVertices()){
             throw new RuntimeException("Graph has cycle");
        }
         return sortedList;
     }

     //topological sort using dfs
    public static void solve(com.gyan.datastructure.graph.practice.unweighted.Graph graph, int source, boolean[] visited, Stack<Integer> stack){

         visited[source] = true;
         for (int neighbour:graph.getNeighbours(source)){
             if(!visited[neighbour])
                 solve(graph,neighbour,visited,stack);
         }
         stack.push(source);
    }
    public static void main(String[] args) {
        Graph graph = createGraph();
        System.out.println("Topological Order : "+topologicalSort(graph));
        com.gyan.datastructure.graph.practice.unweighted.Graph graph1 = createGraph2();
        Stack<Integer> stack = new Stack<>();
        boolean[] visited = {false,false,false,false,false};
        TopologicalSort.solve(graph1,0,visited,stack);
        while (!stack.isEmpty()){
            System.out.println(stack.pop());
        }
    }

    public static Graph createGraph(){
        Graph graph = new AdjacencySetGraph( Graph.GraphType.DIRECTED,5);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','D');
        graph.addEdge('C','E');
        graph.addEdge('E','B');
        graph.addEdge('E','D');
            return graph;
    }
    public static com.gyan.datastructure.graph.practice.unweighted.Graph createGraph2(){
        com.gyan.datastructure.graph.practice.unweighted.Graph graph =  new AdjacencySet( 5, com.gyan.datastructure.graph.practice.unweighted.Graph.GraphType.DIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(2,4);
        graph.addEdge(4,1);
        graph.addEdge(4,3);
        return graph;
    }

}
