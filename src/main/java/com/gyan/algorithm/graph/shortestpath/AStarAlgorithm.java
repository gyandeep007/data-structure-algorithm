package com.gyan.algorithm.graph.shortestpath;

import java.util.Comparator;
import java.util.PriorityQueue;

public class AStarAlgorithm {

    public static int solve(int[][] matrix,int startRow,int startCol,int endRow,int endCol){

        NodeInfo[][] nodes = initializeNode(matrix);
        NodeInfo startNode = nodes[startRow][startCol];
        NodeInfo endNode = nodes[endRow][endCol];

        startNode.distanceFromStart=0;
        startNode.estimatedDistanceToEnd = calculateManhattanDistance(startNode,endNode);

        PriorityQueue<NodeInfo> queue = new PriorityQueue<>();
        queue.add(startNode);

        while (!queue.isEmpty()){

        }

return 0;
    }

    public static int calculateManhattanDistance(NodeInfo start,NodeInfo end){
        int currentRow = start.row;
        int currentCol = start.col;
        int endRow = end.row;
        int endCol = end.col;
        return Math.abs(currentRow-endRow)+Math.abs(currentCol-endCol);
    }

    public static NodeInfo[][] initializeNode(int[][] matrix){
        int n = matrix.length;
        int m = matrix[0].length;
        NodeInfo[][] nodes = new NodeInfo[n][m];

        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                nodes[i][j] = new NodeInfo(i,j,matrix[i][j]);
            }
        }
        return nodes;
    }

    public static class NodeInfo{
        String id = "";
        int row;
        int col;
        int val;
        int distanceFromStart = Integer.MAX_VALUE;
        int estimatedDistanceToEnd;
        String cameFrom = "";

        public NodeInfo(int row, int col, int val) {
            this.row = row;
            this.col = col;
            this.val = val;
        }
    }
}
