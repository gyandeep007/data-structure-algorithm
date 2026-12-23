package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v4.Graph;
import com.gyan.datastructure.graph.v4.impl.Neighbour;
import com.gyan.util.Utility;

import java.util.Arrays;
import java.util.List;

public class BellmanFord {
    public static void solve(Graph graph,int source){
        int n= graph.size();
        int[] distance = new int[n];
        int[] parent = new int[n];
        Arrays.fill(distance,Integer.MAX_VALUE);
        distance[source]=source;
        parent[source]=source;

        for (int i=0;i<n-1;i++){

            for (Neighbour edge:graph.getEdges()){
                if(distance[edge.source] != Integer.MAX_VALUE && distance[edge.source]+edge.weight < distance[edge.destination]){
                    distance[edge.destination] = distance[edge.source]+ edge.weight;
                    parent[edge.destination] = edge.source;
                }
            }
        }

        for (Neighbour edge:graph.getEdges()){
            if(distance[edge.source] != Integer.MAX_VALUE && distance[edge.source]+edge.weight < distance[edge.destination]){
               throw new RuntimeException("negative Cycle is detected");
            }
        }
        System.out.println("distance info");
        Utility.printArray(distance);
        System.out.println("parent info");
        Utility.printArray(parent);
    }


    public static boolean detectArbitrage(double[][] currencies){
        double[][] currenciesInLog = convertToLog(currencies);
        return foundNegativeWeightCycle(currenciesInLog,0);

    }

    public static boolean foundNegativeWeightCycle(double[][] graph,int source){
        double[] distanceFromStart = new double[graph.length];
        Arrays.fill(distanceFromStart,Integer.MAX_VALUE);
        distanceFromStart[source] = 0;
        for (int i=0;i< graph.length-1;i++){
            if(!relaxEdgeAndUpdate(graph,distanceFromStart))
                return false;
        }
        return relaxEdgeAndUpdate(graph,distanceFromStart);
    }

    private static boolean relaxEdgeAndUpdate(double[][] graph, double[] distanceFromStart) {
        boolean updated = false;
        for (int i=0;i<graph.length;i++){//let i be the source vertex
            for (int j=0;j<graph.length;j++){  //j will be the neighbour of i
                double newDistance = distanceFromStart[i]+graph[i][j];
                if(newDistance<distanceFromStart[j]){
                    updated=true;
                    distanceFromStart[j] = newDistance;
                }
            }
        }

        return updated;
    }

    private static double[][] convertToLog(double[][] currencies) {
        int n = currencies.length;
        int m = currencies[0].length;
        double[][] currenciesInLog = new double[n][m];
        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                currenciesInLog[i][j] = -Math.log10(currencies[i][j]);
            }
        }
        return currenciesInLog;
    }
}
