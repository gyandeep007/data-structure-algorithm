package com.gyan.algorithm.graph;

import com.gyan.datastructure.graph.practice.unweighted.Graph;

import java.util.ArrayDeque;
import java.util.Queue;

public class GraphProblem {
    public static boolean hasPath(Graph graph,char source,char destination,boolean[] visited){
        System.out.println("checking for source "+source+" and destination"+destination);
        if(source == destination)
            return true;
        visited[source-'A']=true;

        for (char neighbour: graph.getNeighbours(source)) {
            System.out.println("calling for neighbour "+neighbour);
            if (!visited[neighbour - 'A'] && hasPath(graph, neighbour, destination, visited))
                return true;
        }
        return false;
    }

    //program to check a given graph is bipartite or not
    public static boolean checkBipartite(Graph graph,int[] colors,int source,int color){
        colors[source] = color;

        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        while (!queue.isEmpty()){
            int current = queue.poll();
            for (int neighbour :graph.getNeighbours(current)){
                if(colors[neighbour] == colors[current])
                    return false;
                else if(colors[neighbour] == -1) {
                    colors[neighbour] = colors[current] ^ 1;
                    queue.add(neighbour);
                }
            }
        }
        return true;
    }
    //print all path from source to destination in a directed graph
    public static void printAllPath(Graph graph,int source,int destination,String path){
        if(source == destination){
            System.out.println(path);
            return;
        }



        for (int neighbour:graph.getNeighbours(source)){

              printAllPath(graph, neighbour, destination, path+"-->"+neighbour);


        }
    }

}
