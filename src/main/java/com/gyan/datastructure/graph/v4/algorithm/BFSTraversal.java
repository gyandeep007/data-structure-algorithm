package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v4.Graph;
import com.gyan.datastructure.graph.v4.impl.Neighbour;


import java.util.ArrayDeque;
import java.util.Queue;

public class  BFSTraversal {
    public static void bfs(Graph graph){
        int n = graph.size();
        boolean[] visited = new boolean[n];
        for (int i = 0; i <n ; i++) {
            if(!visited[i]){
                bfsUtil(graph,i,visited);
            }
        }
    }
    public static void bfsUtil(Graph graph,int source,boolean[] visited){
        int n = graph.size();
        Queue<Integer> queue  =new ArrayDeque<>();
        queue.add(source);
        visited[source]= true;
        while (!queue.isEmpty()){
            int current = queue.poll();
            for (Neighbour neighbour :graph.getNeighbours(current)){
                if(!visited[neighbour.destination]){
                    visited[neighbour.destination] = true;
                    queue.add(neighbour.destination);
                }
            }
        }
    }
}
