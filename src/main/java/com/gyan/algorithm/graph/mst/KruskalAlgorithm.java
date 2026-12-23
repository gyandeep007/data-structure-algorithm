package com.gyan.algorithm.graph.mst;

import com.gyan.datastructure.graph.generic.AdjacencySetWeightedGraph;
import com.gyan.datastructure.graph.generic.WeightedGraph;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class KruskalAlgorithm {

    public static void kruskal(WeightedGraph graph) {
        PriorityQueue<EdgeInfo> queue = new PriorityQueue<>();
        for (char vertex : graph.getVertices()) {
            for (char neighbour : graph.getAdjacentVertices(vertex)) {
                queue.add(new EdgeInfo(vertex, neighbour, graph.getEdgeWeight(vertex, neighbour)));
            }
        }

        DisjointSet set = new DisjointSet(graph.getNumOfVertices());
        Set<Character> visitedVertices = new HashSet<>();
        Set<String> spanningTree = new HashSet<>();

        while (!queue.isEmpty() && spanningTree.size() < graph.getNumOfVertices() - 1) {

            EdgeInfo edgeInfo = queue.poll();
            char x = set.find(edgeInfo.vertex1);
            char y = set.find(edgeInfo.vertex2);

            if (x != y) {
                spanningTree.add(String.valueOf(edgeInfo.vertex1) + "-->" + String.valueOf(edgeInfo.vertex2));
                visitedVertices.add(edgeInfo.vertex1);
                visitedVertices.add(edgeInfo.vertex2);
                set.union(x, y);
            }
        }
        if (visitedVertices.size() != graph.getNumOfVertices()) {
            System.out.println("Spanning tree is not possible");
        } else {
            System.out.println("Minimum spanning tree using kruskal's algorithm");
            for (String neighbour : spanningTree) {
                System.out.println(neighbour);
            }
        }
    }

    public static void main(String[] args) {
        WeightedGraph graph = createGraph();
        kruskal(graph);
    }

    public static WeightedGraph createGraph() {
        WeightedGraph graph = new AdjacencySetWeightedGraph(6, WeightedGraph.GraphType.UNDIRECTED);
        graph.addEdge('A', 'E', 5);
        graph.addEdge('A', 'B', 3);
        graph.addEdge('A', 'C', 15);
        graph.addEdge('B', 'E', 5);
        graph.addEdge('B', 'F', 8);
        graph.addEdge('B', 'C', 2);
        graph.addEdge('C', 'F', 9);
        graph.addEdge('E', 'F', 4);
        graph.addEdge('E', 'D', 11);
        graph.addEdge('F', 'D', 4);
        return graph;
    }

    static class EdgeInfo implements Comparable{
        char vertex1;
        char vertex2;
        int weight;

        public EdgeInfo(char vertex1, char vertex2, int weight) {
            this.vertex1 = vertex1;
            this.vertex2 = vertex2;
            this.weight = weight;
        }

        @Override
        public String toString() {
            return "EdgeInfo{" +
                    "vertex1=" + vertex1 +
                    ", vertex2=" + vertex2 +
                    ", weight=" + weight +
                    '}';
        }

        @Override
        public int compareTo(Object o) {
            if(o instanceof EdgeInfo) {
                EdgeInfo other=(EdgeInfo) o;
                return this.weight<other.weight?-1:1;
            }
            throw  new ClassCastException("Unable to cast");
        }
    }
}
