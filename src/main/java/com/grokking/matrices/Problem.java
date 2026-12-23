package com.grokking.matrices;

import java.util.ArrayDeque;
import java.util.Queue;

public class Problem {
    static int[][] directions = {{0,1},{1,0},{0,-1},{-1,0}};


    public static void rotateMatrix(int[][] matrix){
        int n=matrix.length;

            for (int row=0;row<n/2;row++){
                for (int col=row;col<n-row-1;col++){
                    int temp = matrix[n-1-col][row];
                    matrix[n-1-col][row] = matrix[n-row-1][n-col-1];
                    matrix[n-row-1][n-col-1] = matrix[col][n-row-1];
                    matrix[col][n-row-1] = matrix[row][col];
                    matrix[row][col] = temp;
                }
            }
 }

    public static int numberOfCleanRooms(int[][] room) {
        int n = room.length;
        int m = room[0].length;
        int clean=0;
        int row=0;
        int col=0;
        int[][] directions = {{0,1},{1,0},{0,-1},{-1,0}};
        int direction=0;
        while ((room[row][col]>>(direction+1)&1)==0){
            if(room[row][col] == 0){
                clean++;
            }
            room[row][col] |= 1<<(direction+1);
            int nextRow = row+directions[direction][0];
            int nextCol = col+directions[direction][1];
            if(nextRow>=0&&nextRow<room.length&&nextCol>=0&&nextCol<room[0].length&&room[nextRow][nextCol]!=1){
                row = nextRow;
                col = nextCol;
            }else {
                direction = (direction+1)%4;
            }
        }
        return clean;
    }


    public static int shortestBridge(int[][] grid){

        int n = grid.length;
        int m = grid[0].length;
        int maxCount=0;
        boolean found=false;
        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][m];
        for(int i=0;i<n && !found;i++){
            for(int j=0;j<m && !found;j++){
                if(grid[i][j] == 1) {
                    dfs(grid, i, j, queue, visited);
                    found = true;
                }
            }
        }

        while(true){
            int count = queue.size();
            if(count ==0){
                break;
            }
            while(count>0){
                count--;
                int[] current = queue.poll();
                int row = current[0];
                int col = current[1];
                for(int k=0;k<directions.length;k++){
                    int nextRow = row+directions[k][0];
                    int nextCol = col+directions[k][1];
                    if(isValid(grid,nextRow,nextCol,visited)){
                    if(grid[nextRow][nextCol] == 1){
                        return maxCount;
                    }
                        visited[nextRow][nextCol] = true;
                        queue.add(new int[]{nextRow,nextCol});
                    }
                }
            }
            maxCount++;
        }
        return maxCount;

    }

    public static void dfs(int[][] mat,int row,int col,Queue<int[]> queue,boolean[][] visited){
        queue.add(new int[]{row,col});
        visited[row][col] = true;
        for(int i=0;i<directions.length;i++){
            int nextRow = row+directions[i][0];
            int nextCol = col+directions[i][1];
            if(isValid(mat,nextRow,nextCol,visited) && mat[nextRow][nextCol] == 1){
                if(!visited[nextRow][nextCol]) {
                    dfs(mat, nextRow, nextCol, queue, visited);
                }
            }
        }
    }

    public static boolean isValid(int[][] mat,int row,int col,boolean[][] visited){
        if(row<0||row>=mat.length||col<0||col>=mat[0].length||visited[row][col]){
            return false;
        }
        return true;
    }

}
