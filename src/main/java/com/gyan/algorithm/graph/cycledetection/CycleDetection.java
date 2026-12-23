package com.gyan.algorithm.graph.cycledetection;

import com.gyan.datastructure.graph.practice.unweighted.Graph;

public class CycleDetection {
    //cycle detection in undirected graph
     //1. using dfs + parent
    public static boolean hasCycle(Graph graph,boolean[] visited,char source,char parent){
//        mark current vertex visible true
        visited[source-'A']=true;
//check for each neighbour
        for (char neighbour:graph.getNeighbours(source)){
//            if neighbour is not visited
            if(!visited[neighbour-'A'] ){
//                check cycle exist in neighbour
                if(hasCycle(graph,visited,neighbour,source))
                    return true;
//            if neighbour is already visited and neighbour is not equal to parent
            }else if(visited[neighbour-'A'] && neighbour != parent)
                return true;
        }
        return false;
    }
    public static boolean hasCycleUtil(Graph graph,char source){
        boolean[] visited = new boolean[graph.getAllVertices().size()];
        for (char vertex:graph.getAllVerticesByName()) {
           if( !visited[vertex-'A'] && hasCycle(graph,visited,source,' ')){
               return true;
           }
        }
        return false;
    }

    //detect cycle in directed graph
    public static boolean hasCycleDirected(Graph graph,boolean[] visited,boolean[] stack,int source){
        visited[source] = true;
        stack[source] = true;
        for (int neighbour: graph.getNeighbours(source)){
            if(stack[neighbour])
                return true;
            if(!visited[neighbour])
                return hasCycleDirected(graph,visited,stack,neighbour);
        }
        stack[source]=false;
        return false;
    }

}
