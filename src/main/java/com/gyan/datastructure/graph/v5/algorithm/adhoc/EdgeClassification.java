package com.gyan.datastructure.graph.v5.algorithm.adhoc;

import com.gyan.datastructure.graph.v5.Graph;
import com.gyan.datastructure.graph.v5.Neighbour;

import java.util.ArrayList;
import java.util.List;

public class EdgeClassification {

    public static void dfs(Graph graph,int src){
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        for (int i=0;i<n;i++){
            if(!visited[i]){
                dfsUtil(graph,i,-1,visited);
            }
        }
    }

    public static void dfsUtil(Graph graph,int src,int parent,boolean[] visited){
        visited[src] = true;
        for (Neighbour neighbour:graph.getNeighbours(src)){
            if(!visited[neighbour.vertex]){
                dfsUtil(graph,neighbour.vertex,src,visited);
            }else if(neighbour.vertex != parent){
                System.out.println("Backedge found ["+neighbour.vertex+","+src+"]");
            }
        }
    }
}
