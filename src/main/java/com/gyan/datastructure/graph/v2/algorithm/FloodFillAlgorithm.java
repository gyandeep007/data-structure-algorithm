package com.gyan.datastructure.graph.v2.algorithm;

public class FloodFillAlgorithm {
    public static final int[] row = {0,0,-1,+1};
    public static final int[] col = {-1,+1,0,0};

    public static void solve1(int[][] matrix,int sr,int sc,int targetColor,int originalColor){
        if(!isValid(matrix,sr,sc,originalColor)){
            return;
        }

        matrix[sr][sc] = targetColor;
        for (int i = 0; i < row.length ; i++) {
            solve1(matrix,sr+row[i],sc+col[i],targetColor,originalColor);
        }
    }

    private static boolean isValid(int[][] matrix, int sr, int sc, int originalColor) {
        if(sr>=0 && sr<matrix.length&&sc>=0&&sc<matrix[0].length&& matrix[sr][sc] == originalColor)
            return true;
        return false;
    }
}
