package com.gyan.datastructure.graph.v5.algorithm.adhoc;

import com.gyan.datastructure.graph.v5.Graph;
import com.gyan.datastructure.graph.v5.Neighbour;
import org.apache.commons.lang3.tuple.Pair;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ArticulationPointAndBridge {

    static Set<Integer> articulationPoints = new HashSet<>();
    static List<Pair<Integer,Integer>> bridges = new ArrayList<>();
    static int time=0;
    public static void solve(Graph graph,int src){
        int n = graph.getVertices().size();
        int[] discovery = new int[n+1];
        int[] lowest = new int[n+1];
        boolean[] visited = new boolean[n];
        dfsUtil(graph,src,0,discovery,lowest,visited);
        System.out.println("Articulation points:"+articulationPoints);
        System.out.println("Bridge :"+bridges);
    }

    public static void dfsUtil(Graph graph,int src,int parent,int[] discovery,int[] lowest,boolean[] visited){
        visited[src] = true;
        discovery[src]=lowest[src]=++time;
        int child = 0;
        for (Neighbour neighbour:graph.getNeighbours(src)){
            if(!visited[neighbour.vertex]){
                child++;
                dfsUtil(graph, neighbour.vertex, src,discovery,lowest,visited);
                lowest[src] = Math.min(lowest[src],lowest[neighbour.vertex]);

                //calculate bridge
                if(lowest[neighbour.vertex]>discovery[src]){
                    bridges.add(Pair.of(src,neighbour.vertex));
                }

                //calculate articulation point
                if(parent != 0 && lowest[neighbour.vertex]>=discovery[src]){
                    articulationPoints.add(src);
                }

            }else if(neighbour.vertex != parent){
                lowest[src] = Math.min(discovery[neighbour.vertex],lowest[src]);
            }
        }
        if(parent == 0 && child>1){
            articulationPoints.add(src);
        }
    }


}
