package com.google.competitive.dynamicprograming;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RerootingPattern {

    List<List<Integer>> graph;
    int[] count;
    int[] sum;
    boolean[] visited;


    public void initializeGraph(int nodes,int[][] edges){
        graph = new ArrayList<>();
        for(int i=0;i<nodes;i++){
            graph.add(new ArrayList<>());
        }
        for(int[] edge:edges){
            int src = edge[0];
            int dest = edge[1];
            graph.get(src).add(dest);
            graph.get(dest).add(src);
        }
    }

    public int[] sumOfNodes(int[][] edges,int nodes){
        initializeGraph(nodes,edges);
         count = new int[nodes];
         sum = new int[nodes];
         visited = new boolean[nodes];

         bottomUp(graph,0);
        Arrays.fill(visited,false);
         topDown(0);
        return count;
    }

    public void bottomUp(List<List<Integer>> graph,int src){
        visited[src] = true;
        count[src] = 1;

        for (int dest:graph.get(src)){
            if(!visited[dest]) {
                bottomUp(graph, dest);
                count[src] +=count[dest];
                sum[src] += sum[dest]+count[dest];
            }
        }


    }

    public void topDown(int src){
        visited[src] = true;
        for(int dest:graph.get(src)){
            if(!visited[dest]){
                sum[dest] = sum[src]-count[dest]+graph.size()-count[dest];
                topDown(dest);
            }
        }
    }


}
