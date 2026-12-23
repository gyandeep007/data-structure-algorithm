package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v4.Graph;
import com.gyan.datastructure.graph.v4.impl.Neighbour;

public class DFSTraversal {

    public static void dfsUtil(Graph graph,int source,boolean[] visited){
        visited[source] = true;
        for (Neighbour neighbour:graph.getNeighbours(source)){
            if(!visited[neighbour.destination]){
                dfsUtil(graph,neighbour.destination,visited);
            }
        }
    }
}
