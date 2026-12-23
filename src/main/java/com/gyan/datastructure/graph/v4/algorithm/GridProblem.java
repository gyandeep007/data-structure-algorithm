package com.gyan.datastructure.graph.v4.algorithm;

import com.gyan.datastructure.graph.v4.Graph;
import com.gyan.datastructure.trie.v2.Node;
import com.gyan.datastructure.trie.v2.Trie;
import com.gyan.util.Utility;

import org.apache.commons.lang3.tuple.Pair;

import java.util.*;

public class GridProblem {
    static int[][] twoDirection = {
            {0,1},{1,0}
    };
    static int[][] fourDirection = {
            {0,1},{1,0},{0,-1},{-1,0}
    };

    public static boolean isValidPath(int[][] grid,int row,int col,boolean[][] visited){
       // System.out.println(row+"-->"+col);
        if(row<0||row>= grid.length||col<0||col>=grid[0].length||visited[row][col])
            return false;
        return true;
    }

    public static boolean isValidPath(char[][] grid,int row,int col,boolean[][] visited){
        // System.out.println(row+"-->"+col);
        if(row<0||row>= grid.length||col<0||col>=grid[0].length||visited[row][col])
            return false;
        return true;
    }

    public static void allPath(int[][] grid){
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        List<List<Pair>> output = new ArrayList<>();
        Pair source = Pair.of(0,0);
        List<Pair> currentPath = new ArrayList<>();
        bfs(grid,source,visited,currentPath,output);

        for (List<Pair> path:output)
            System.out.println(path);
    }

    private static void bfs(int[][] grid, Pair source, boolean[][] visited, List<Pair> currentPath, List<List<Pair>> output) {

        if(source.first == grid.length-1 && source.second == grid.length-1){
            currentPath.add(source);
            output.add(new ArrayList<>(currentPath));

            currentPath.remove(currentPath.size()-1);
            return;
        }
        visited[source.first][source.second] =  true;
        System.out.println("going to "+source);
        currentPath.add(source);

        for (int i=0;i< twoDirection.length;i++){
            int newFirst = source.first+ twoDirection[i][0];
            int newSecond = source.second+ twoDirection[i][1];{
                if(isValidPath(grid,newFirst,newSecond,visited)){
                    bfs(grid,Pair.of(newFirst,newSecond),visited,currentPath,output);
                }
            }
        }
        System.out.println("returning from "+source);
        currentPath.remove(currentPath.size()-1);
        visited[source.first][source.second] = false;
    }


    public static int minPathSum(int[][] grid){
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        Pair source = Pair.of(0,0);
        return minPathSumUtil(grid,source,visited);
    }

    public static int minPathSumUtil(int[][] grid,Pair source,boolean[][] visited){
        if(source.first == grid.length-1 && source.second == grid.length-1){
            return grid[source.first][source.second];
        }
        visited[source.first][source.second] = true;
        int pathSum = Integer.MAX_VALUE;
        for (int i = 0; i < twoDirection.length ; i++) {
            int newFirst = source.first+twoDirection[i][0];
            int newSecond = source.second+twoDirection[i][1];
            if(isValidPath(grid,newFirst,newSecond,visited)){
                pathSum = Math.min(pathSum,minPathSumUtil(grid,Pair.of(newFirst,newSecond),visited));
            }
        }
        visited[source.first][source.second]=false;
        return grid[source.first][source.second]+pathSum;
    }
    //adding memoization
    public static int minPathSumDp(int[][] grid){
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        int[][] dp = new int[n][n];
        Utility.fill2DArray(dp,-1);
        Pair source = Pair.of(0,0);
        return minPathSumUtilDP(grid,source,visited,dp);
    }

    public static int minPathSumUtilDP(int[][] grid,Pair source,boolean[][] visited,int[][] dp){
        if(source.first == grid.length-1 && source.second == grid.length-1){
            return grid[source.first][source.second];
        }
        if(dp[source.first][source.second] !=-1)
            return dp[source.first][source.second];
        visited[source.first][source.second] = true;
        int pathSum = Integer.MAX_VALUE;
        for (int i = 0; i < twoDirection.length ; i++) {
            int newFirst = source.first+twoDirection[i][0];
            int newSecond = source.second+twoDirection[i][1];
            if(isValidPath(grid,newFirst,newSecond,visited)){
                pathSum = Math.min(pathSum,minPathSumUtilDP(grid,Pair.of(newFirst,newSecond),visited,dp));
            }
        }
        visited[source.first][source.second]=false;
        return dp[source.first][source.second]= grid[source.first][source.second]+pathSum;
    }

    //adding tabulation
    public static int minPathSumTabulation(int[][] grid){
        int n = grid.length;
        int[][] dp = new int[n][n];
        dp[0][0] = grid[0][0];

        for (int i = 1; i <n ; i++) {
           dp[0][i] = dp[0][i-1]+grid[0][i];
        }
        for (int i = 1; i <n ; i++) {
            dp[i][0] = dp[i-1][0]+grid[i][0];
        }

        for (int i = 1; i <n ; i++) {
            for (int j = 1; j <n ; j++) {
                dp[i][j] = Math.min(dp[i-1][j],dp[i][j-1])+grid[i][j];
            }
        }
        return dp[n-1][n-1];
    }

    //minimum path sum using bfs

    static class Pair{
        int first;
        int second;

        public Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
        public static Pair of(int first,int second){
            return new Pair(first,second);
        }

        @Override
        public String toString() {
            return "{"+  first +
                    "," + second +
                    "}";
        }
    }

    //print path from start to end
    // allowed direction right and down
    public static String solve1(int[][] grid,Position start,Position end,String path,boolean[][] visited){
        if(start.equals(end)){
           return   path+end;
        }
        visited[start.row][start.col] = true;
        path=path+start+"-->";
        for (int i = 0; i <twoDirection.length ; i++) {
            int nextRow = start.row+twoDirection[i][0];
            int nextCol = start.col+twoDirection[i][1];
            if(isValidPath(grid,nextRow,nextCol,visited)){
              String pathFound =   solve1(grid,Position.of(nextRow,nextCol),end,path,visited);
              if(pathFound != null)
                  return pathFound;
            }
        }
        return null;
    }
    //print all path from start to end
    public static boolean solve2(int[][] grid,Position start,Position end,String path,boolean[][] visited,List<String> allPath){
        if(start.equals(end)){
            allPath.add(path+end);
            return  true;
        }
        visited[start.row][start.col] = true;
        path=path+start+"-->";
        boolean pathFound = false;
        for (int i = 0; i <twoDirection.length ; i++) {
            int nextRow = start.row+twoDirection[i][0];
            int nextCol = start.col+twoDirection[i][1];
            if(isValidPath(grid,nextRow,nextCol,visited)){
                //checking if any neighbour found path
                 if(solve2(grid,Position.of(nextRow,nextCol),end,path,visited,allPath)){
                     pathFound=true;
                 }

            }
        }
        visited[start.row][start.col]= false;
        return pathFound;
    }

    //count all path from start (0,0) to end (row-1,col-1)
    //time complexity : O(2^total number of element) O(2^row+col)
    public static int solve3(int row,int col){
        if(row==0 || col==0)
            return 1;
        return solve3(row-1,col)+solve3(row,col-1);
    }

    //adding memoization
    public static int solve4(int row,int col,int[][] dp){
        if(row==0 || col ==0)
            return 1;
        if(dp[row][col] != -1) {
            System.out.println("getting from cache");
            return dp[row][col];
        }
        int leftWay = dp[row][col] = solve4(row,col-1,dp);
        int upWay = dp[row][col] = solve4(row-1,col,dp);
        return dp[row][col] = leftWay+upWay;
    }

    //adding tabulation
    public static int solve5(int row,int col){
        int[][] dp = new int[row+1][col+1];
        for (int i = 0; i <row+1 ; i++) {
            dp[i][0]=1;
        }
        for (int i = 0; i < col+1 ; i++) {
            dp[0][i]=1;
        }

        for (int i = 1; i <row+1 ; i++) {
            for (int j = 1; j <col+1 ; j++) {
                dp[i][j] = dp[i-1][j]+dp[i][j-1];
            }
        }
        return dp[row][col];
    }

    public static class Position{
        int row;
        int col;

        public Position(int row, int col) {
            this.row = row;
            this.col = col;
        }

        public static Position of(int row,int col){
            return new Position(row,col);
        }

        @Override
        public boolean equals(Object other) {
            Position obj = (Position) other;
            return this.row == obj.row && this.col == obj.col;
        }

        @Override
        public String toString() {
            return "("+this.row+","+this.col+")";
        }
    }

    public static List<Integer> riverSize(int[][] grid){
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        List<Integer> sizes = new ArrayList<>();
        int size=0;
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <m ; j++) {
                if(!visited[i][j] && grid[i][j] == 1){
                   size = solve6(grid,Position.of(i,j),visited);
                   sizes.add(size);
                }
            }
        }
        return sizes;
    }
    public static int solve6(int[][] grid,Position current,boolean[][] visited){
        visited[current.row][current.col] = true;
        int count = 1;
        for (int i = 0; i < fourDirection.length ; i++) {
            int nextRow = current.row+fourDirection[i][0];
            int nextCol = current.col+fourDirection[i][1];
            if(isValidPath(grid,nextRow,nextCol,visited) && grid[nextRow][nextCol] == 1){
              count+= solve6(grid,Position.of(nextRow,nextCol),visited);
            }
        }
        return count;
    }

    public static List<String> boggleWord(char[][] board,List<String> words){
        Trie trie = new Trie();
        for (String word:words){
            trie.insert(word);
        }
        Node root = trie.getRoot();
        List<String> wordsFound = new ArrayList<>();
        for (int i = 0; i <board.length ; i++) {
            for (int j = 0; j <board[0].length ; j++) {
                boolean[][] visited = new boolean[board.length][board[0].length];
                boggleWord(board,Position.of(i,j),"",wordsFound,root,visited);
            }
        }



        return wordsFound;
    }

    public static void boggleWord(char[][] board, Position current, String word,List<String> words, Node currentVal, boolean[][] visited){

        if(!currentVal.hasChild(board[current.row][current.col])){
            return;
        }
        visited[current.row][current.col]=true;
        currentVal = currentVal.getChild(board[current.row][current.col]);
        word = word+currentVal.getValue();
        if(currentVal.isWord()){
            words.add(word);
        }

        for (int i=0;i< fourDirection.length;i++){
            int newRow = current.row+fourDirection[i][0];
            int newCol = current.col+fourDirection[i][1];
            if(isValidPath(board,newRow,newCol,visited)){
                boggleWord(board,Position.of(newRow,newCol),word,words,currentVal,visited);
            }
        }
        visited[current.row][current.col] =false;

    }


    //waterfall streams
    public static int[] solve11(int[][] matrix,int source){
        int[] rowAbove = matrix[0];
        rowAbove[source] = -100;
        for (int i = 1; i < matrix.length ; i++) {
            int[] currentRow = matrix[i];

            for (int idx=0;idx<rowAbove.length;idx++){
                int valueAbove = rowAbove[idx];
                boolean hasWaterAbove = valueAbove<0;
                boolean hasBlock = currentRow[idx] == 1;

                if(!hasWaterAbove)
                    continue;
                if(!hasBlock) {
                    currentRow[idx] += valueAbove;
                    continue;
                }

                int splitWater = valueAbove/2;
                int rightIndex = idx;
                while (rightIndex+1< rowAbove.length){
                    rightIndex+=1;
                    if(rowAbove[rightIndex] == 1){
                        break;
                    }
                    if(currentRow[rightIndex] != 1){
                        currentRow[rightIndex] +=splitWater;
                        break;
                    }
                }
                int leftIndex = idx;
                while (leftIndex-1>0){
                    leftIndex-=1;
                    if(rowAbove[leftIndex] == 1){
                        break;
                    }
                    if(currentRow[leftIndex] != 1){
                        currentRow[leftIndex] +=splitWater;
                        break;
                    }
                }
            }
            rowAbove = matrix[i];
        }
        return rowAbove;
    }

    //square of zeros
    //O(n4)  space O(n3)
    public static boolean solve12(int[][] matrix){
        int n = matrix.length;
        Map<String, Boolean> cache = new HashMap<>();
        return  hasSquareOfZeros(matrix,0,0,n-1,n-1,cache);
    }

    public static boolean hasSquareOfZeros(int[][] matrix,int r1,int c1,int r2,int c2,Map<String, Boolean> cache){

        if(r1>=r2 || c1>=c2)
            return false;

        String key = r1+"-"+c1+"-"+r2+"-"+c2;
        if(cache.containsKey(key))
            return cache.get(key);

        boolean temp = isSquareOfZeros(matrix,r1,c1,r2,c2)
                || hasSquareOfZeros(matrix,r1+1,c1+1,r2-1,c2-1,cache)
                ||hasSquareOfZeros(matrix,r1+1,c1+1,r2,c2,cache)
                ||hasSquareOfZeros(matrix,r1,c1+1,r2-1,c2,cache)
                ||hasSquareOfZeros(matrix,r1,c1,r2-1,c2-1,cache)
                ||hasSquareOfZeros(matrix,r1+1,c1,r2,c2-1,cache);

         cache.put(key,temp);
        return cache.get(key);

    }

    public static boolean isSquareOfZeros(int[][] matrix,int r1,int c1,int r2,int c2){
    try {
        for (int row = r1; row < r2 + 1; row++) {
            if (matrix[row][c1] != 0 || matrix[row][c2] != 0)
                return false;
        }

        for (int col = c1; col < c2 + 1; col++) {
            if (matrix[r1][col] != 0 || matrix[r2][col] != 0)
                return false;
        }
        return true;
    }catch (Exception e){
        System.out.println("r1:"+r1+"c12:"+c1+"r2:"+r2+"c2:"+c2);
    }
        return false;
    }

    //iterative solution

    public static boolean solve12V1(int[][] matrix){
        int n=matrix.length;
        for (int topRow = 0; topRow <n ; topRow++) {
            for (int topCol = 0; topCol < n; topCol++) {
                for (int length=2;length<n;length++){
                    int rightRow = topRow+length;
                    int bottomCol = topCol+length;

                    if(rightRow <n && bottomCol<n){
                       if( isSquareOfZeros(matrix,topRow,topCol,rightRow,bottomCol)){
                           System.out.println("r1:"+topRow+"\nc1:"+topCol+"\nr2:"+rightRow+"\nc2:"+bottomCol);
                           return true;
                       }
                    }
                }
            }
        }
        return false;
    }

    public static void preComputeNumOfZeros(int[][] matrix){
        int n = matrix.length;
        int[][][] infoMatrix = new int[matrix.length][matrix.length][2];
        infoMatrix[n-1][n-1] = matrix[n-1][n-1] == 0?new int[]{1,1}:new int[]{0,0};
        for (int row = n-1; row >=0 ; row--) {
            for (int col = n-1; col >0 ; col--) {

            }
        }
    }

}
