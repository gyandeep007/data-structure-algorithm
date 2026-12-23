package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.datastructure.disjointset.DisjointSet;
import com.gyan.datastructure.disjointset.DisjointSetByRank;
import com.gyan.datastructure.graph.v2.weighted.Graph;
import com.gyan.datastructure.graph.v2.weighted.impl.AdjacencyEdgeList;
import com.gyan.datastructure.graph.v2.weighted.impl.Edge;
import lombok.AllArgsConstructor;

import java.util.*;

public class  MinimumSpanningTree {

    //edge based
    public static MST kruskal(Graph graph) {
        int totalVertex = graph.getVertices().size();
        DisjointSet ds = new DisjointSetByRank(totalVertex);
        int count=0;
        int cost = 0;
        Set<Edge> vertices = new HashSet<>();
        List<Edge> edges = graph.getEdges();
        Collections.sort(edges, Comparator.comparingInt(Edge::getWeight));
        for (Edge edge :edges) {
            if(!ds.union(edge.getSource(),edge.getDestination())) {
                continue;
            }
            cost+=edge.getWeight();
            vertices.add(edge);

            count++;
            if(count+1 == totalVertex){
                break;
            }
        }
        return new MST(cost,vertices);
    }

    //calculate minimum spanning tree using prim's
    //undiredted weighted
    //vertex-based
    public static int solve5(AdjacencyEdgeList graph, int source){
        PriorityQueue<EdgeInfo> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
        int n = graph.getVertices().size();
        boolean[] visited = new boolean[n];
        int cost = 0;
        pq.add(new EdgeInfo(0,0));
        int count=0;
        while (!pq.isEmpty()){
            EdgeInfo current = pq.poll();

            visited[current.vertex] = true;
            cost+= current.weight;
            count++;
            if(count == n)
                break;
            for (Edge neighbour : graph.getNeighboursWithWeight(current.vertex)) {
                if(!visited[neighbour.getDestination()]){
                    pq.add(new EdgeInfo(neighbour.getDestination(), neighbour.getWeight()));
                }
            }
        }
        return cost;
    }

    @AllArgsConstructor
    static class MST {
        int cost;
        Set<Edge> vertices;
    }
    @AllArgsConstructor
    static class EdgeInfo{
        int vertex;
        int weight;

        @Override
        public String toString() {
            return "EdgeInfo{" +
                    "vertex=" + vertex +
                    ", weight=" + weight +
                    '}';
        }
    }
}
