package com.grokking.dp;

import java.util.ArrayDeque;
import java.util.Queue;

public class Leetcode576 {
    int[][] directions = {
            {0,1},{1,0},{0,-1},{-1,0}
    };
    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        Queue<Tuple> queue =new ArrayDeque<>();

        queue.add(new Tuple(0,0,0));
        int count=0;
        while(!queue.isEmpty()){
            Tuple current = queue.poll();
            for(int i=0;i<directions.length;i++){
                int nextRow = current.row+directions[i][0];
                int nextCol = current.col+directions[i][1];
                if(isCrossBoundary(nextRow,nextCol,m,n) && current.move+1<=maxMove){
                    count++;
                }else if(current.move<maxMove){
                    queue.add(new Tuple(nextRow,nextCol,current.move+1));
                }
            }
        }
        return count;
    }
    public boolean isCrossBoundary(int row,int col,int m,int n){
        if(row<0||row>=m||col<0||col>=n){
            return true;
        }
        return false;
    }

    static class Tuple{
        int row;
        int col;
        int move;

        public Tuple(int row,int col,int move){
            this.row=row;
            this.col=col;
            this.move=move;
        }
    }
}
