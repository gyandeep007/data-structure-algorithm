package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.Edge;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class BipartiteGraph {
    //determine given undirected graph is bipartite or not
    //1.approach is if it contains odd cycle then it is not bipartite
    public static boolean solve1(Graph graph, int source){
        int n = graph.size();

        int[] level = new int[n];
        Arrays.fill(level,-1);
        Queue<Integer> queue = new ArrayDeque<>();
        level[source] = 0;

        queue.add(source);
        while (!queue.isEmpty()){
            int current = queue.poll();
            for (Edge neighbour : graph.getNeighbours(current)) {
                if( level[neighbour.vertex] == level[neighbour.neighbour]){
                    return false;
                }else if(level[neighbour.neighbour] == -1){
                    level[neighbour.neighbour]=level[neighbour.vertex]+1;
                    queue.add(neighbour.neighbour);
                }

            }
        }
    return true;
    }

    //2. using graph coloring algorithm
    public static boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] colors = new int[n];
        for(int i=0;i<n;i++){
            if(colors[i] == 0 && !solve(graph,i,colors)){
                return false;
            }
        }
        return true;
    }

    public static boolean solve(int[][] graph,int src,int[] colors){
        Queue<Integer> queue = new ArrayDeque<>();
        colors[src]=1;
        queue.add(src);
        while(!queue.isEmpty()){
            int current = queue.poll();
            int neighbourColor = colors[current] == 1?2:1;
            for(int neighbour:graph[current]){
                if(colors[neighbour] ==0){
                    queue.add(neighbour);
                    colors[neighbour] = neighbourColor;
                }
                if(colors[neighbour] !=0 && colors[neighbour] == colors[current]){
                    return false;
                }
            }
        }
        return true;
    }
}
