package com.gyan.algorithm.graph;

import com.gyan.datastructure.graph.generic.AdjacencySetGraph;
import com.gyan.datastructure.graph.generic.Graph;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class GraphTraversal {

    //Depth First Traversal
            //1. pre order
            public static void preOrder(Graph graph,boolean[] visited,char currentVertex){
              if(visited[charIndexToIntIndex(currentVertex)]){
                  return;
              }
              visited[charIndexToIntIndex(currentVertex)] = true;
                System.out.print(currentVertex+"-->");
                for (char adjacentVertex : graph.getAdjacentVertices(currentVertex)){
                    preOrder(graph, visited, adjacentVertex);
                }
            }
            // post order
            public static void postOrder(Graph graph,boolean[] visited,char currentVertex){
               if(visited[charIndexToIntIndex(currentVertex)]){
                   return;
               }
               visited[charIndexToIntIndex(currentVertex)] = true;
               for (char adjacentVertex : graph.getAdjacentVertices(currentVertex)){
                   postOrder(graph, visited, adjacentVertex);
               }
                System.out.print(currentVertex+"-->");
            }
    //Breadth First Search
            public static void bfs(Graph graph,boolean[] visited,char currentVertex){
                Queue<Character> queue = new ArrayDeque<>();
                queue.add(currentVertex);

                while (!queue.isEmpty()){
                    char current = queue.poll();
                    if(visited[charIndexToIntIndex(current)]){
                        continue;
                    }

                    visited[charIndexToIntIndex(current)] = true;
                    System.out.print(current+"-->");
                    for (char adjacentVertex : graph.getAdjacentVertices(current)){
                        if(!visited[charIndexToIntIndex(adjacentVertex)]){
                            queue.add(adjacentVertex);
                        }
                    }
                }
            }
            private static int charIndexToIntIndex(char index){
                index = Character.toLowerCase(index);
                return index - 'a';
            }
            private static char intIndexToCharIndex(int index){
                return Character.toUpperCase((char)(index+97));
            }

    public static void main(String[] args) {
         Graph graph = createGraph();
         char currentVertex = 'A';
         boolean[] visited = new boolean[graph.getNumOfVertices()];

         System.out.println("PreOrder traversal");
         preOrder(graph,visited,currentVertex);
         Arrays.fill(visited,false);
        System.out.println("\nPostOrder traversal");
        postOrder(graph,visited,currentVertex);
        Arrays.fill(visited,false);
        System.out.println("\nbreadth First traversal");
        bfs(graph,visited,currentVertex);
        Arrays.fill(visited,false);
    }

    public static Graph createGraph(){
        Graph graph = new AdjacencySetGraph(Graph.GraphType.UNDIRECTED,5);
        graph.addEdge('A','B');
        graph.addEdge('A','C');
        graph.addEdge('B','D');
        graph.addEdge('C','E');
        graph.addEdge('E','B');
        graph.addEdge('E','D');
        return graph;
    }
}
