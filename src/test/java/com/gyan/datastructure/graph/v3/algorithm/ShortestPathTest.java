package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.AdjacencyList;
import com.gyan.datastructure.graph.v3.impl.EdgeList;
import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShortestPathTest {

    @Test
    void buildDistanceTable1() {
        Graph graph = new AdjacencyList(5, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(2,4);
        graph.addEdge(4,1);
        graph.addEdge(4,3);
        System.out.println(ShortestPath.buildDistanceTable1(graph,0));
    }

    @Test
    void buildDistanceTable2() {
        Graph graph = new AdjacencyList(8, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1,5);
        graph.addEdge(0,7,8);
        graph.addEdge(0,4,9);
        graph.addEdge(1,3,15);
        graph.addEdge(1,2,12);
        graph.addEdge(1,7,4);
        graph.addEdge(2,3,3);
        graph.addEdge(2,6,11);
        graph.addEdge(3,6,9);
        graph.addEdge(4,5,4);
        graph.addEdge(4,6,20);
        graph.addEdge(4,7,5);
        graph.addEdge(5,6,13);
        graph.addEdge(5,2,1);
        graph.addEdge(7,2,7);
        graph.addEdge(7,5,6);
        System.out.println(ShortestPath.buildDistanceTable2(graph,0));
    }

    @Test
    void buildDistanceTable3() {
        Graph graph = new EdgeList(5, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1,2);
        graph.addEdge(0,2,1);
        graph.addEdge(1,3,3);
        graph.addEdge(1,4,-2);
        graph.addEdge(2,1,-5);
        graph.addEdge(2,4,2);
        graph.addEdge(4,3,1);
        System.out.println(ShortestPath.buildDistanceTable3(graph,0));

    }

    @Test
    void buildDistanceTable4() {
        Graph graph = new EdgeList(4, Graph.GraphType.DIRECTED);
        graph.addEdge(0,2,-2);
        graph.addEdge(1,0,4);
        graph.addEdge(1,2,3);
        graph.addEdge(2,3,2);
        graph.addEdge(3,1,-1);
        int[][] matrix = ShortestPath.buildDistanceTable4(graph);
        //Utility.print2DArray(matrix,"i","i");
        for (int i = 0; i <4 ; i++) {
            ArrayUtil.printArray(matrix[i]);
        }
    }

    @Test
    void getPath() {
        Graph graph = new AdjacencyList(5, Graph.GraphType.DIRECTED);
        graph.addEdge(0,1);
        graph.addEdge(0,2);
        graph.addEdge(1,3);
        graph.addEdge(2,4);
        graph.addEdge(4,1);
        graph.addEdge(4,3);
        ShortestPath.DistanceInfo distanceInfo =ShortestPath.buildDistanceTable1(graph,0);
        int source = 4;
        String path = ShortestPath.getPath(source, distanceInfo.parent);
        System.out.println(path);
    }

    @Test
    void findMinimaxPath() {
        int[][] mat = new int[5][5];
        mat[0][1] = 9;
        mat[0][2] = 5;
        mat[0][4] = 4;
        mat[1][2] = 2;
        mat[2][3] = 6;
        mat[2][4] = 1;
        mat[3][1] = 3;
        mat[4][3] = 12;

        Utility.print2DArray(mat,"src","dest");
        ShortestPath.findMinimaxPath(mat);
        Utility.print2DArray(mat,"src","dest");
    }
}
