package com.neetcode;

import java.util.Arrays;

public class LongestIncreasingPath {

        //  static int[][]
        // static{
        static  int[][] direction = {
                {0,1},
                {1,0},
                {0,-1},
                {-1,0}
        };
        //   }
        public int longestIncreasingPath(int[][] matrix) {
            return solveUtil(matrix);
        }


        public int solveUtil(int[][] matrix){
            int n = matrix.length;
            int m = matrix[0].length;
            int longestPath = 0;
            boolean[][] visited = new boolean[n][m];
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    longestPath = Math.max(longestPath,solve1(matrix,i,j,visited));
                }
            }
            return longestPath;
        }

        public int solve1(int[][] grid,int row,int col,boolean[][] visited){
            visited[row][col] = true;
            int ans=0;
            for(int i=0;i<direction.length;i++){
                int nextRow = row+direction[i][0];
                int nextCol = col+direction[i][1];
                if(isValid(grid,nextRow,nextCol,visited) &&
                        grid[row][col]<grid[nextRow][nextCol]){
                    ans=Math.max(ans,solve1(grid,nextRow,nextCol,visited));
                }
            }
            visited[row][col] = false;
            return 1+ans;
        }

        public boolean isValid(int[][] grid,int row,int col,boolean[][] visited){
            if(row<0||row>=grid.length||col<0||col>=grid[0].length||visited[row][col]){
                return false;
            }
            return true;
        }

        //applying dp
        public int longestIncreasingPathDp(int[][] matrix) {
            return solveUtilDp(matrix);
        }


        public int solveUtilDp(int[][] matrix){
            int n = matrix.length;
            int m = matrix[0].length;
            int longestPath = 0;
            int[][] dp = new int[n][m];
            for (int i=0;i<n;i++){
                Arrays.fill(dp[i],-1);
            }
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    if(dp[i][j] != -1) {
                        longestPath = Math.max(longestPath, solve1Dp(matrix, i, j, dp));
                    }
                }
            }
            return longestPath;
        }
        public int solve1Dp(int[][] grid,int row,int col,int[][] dp){
            if(dp[row][col] != -1){
                return dp[row][col];
            }
            int ans=0;
            for(int i=0;i<direction.length;i++){
                int nextRow = row+direction[i][0];
                int nextCol = col+direction[i][1];
                if(isValid(grid,nextRow,nextCol) &&
                        grid[row][col]<grid[nextRow][nextCol]){
                    ans=Math.max(ans,solve1Dp(grid,nextRow,nextCol,dp));
                }
            }

            return dp[row][col]=1+ans;
        }

    public boolean isValid(int[][] grid,int row,int col){
        if(row<0||row>=grid.length||col<0||col>=grid[0].length){
            return false;
        }
        return true;
    }

}
