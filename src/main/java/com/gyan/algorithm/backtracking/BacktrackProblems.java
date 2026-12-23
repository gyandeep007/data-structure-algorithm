package com.gyan.algorithm.backtracking;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.Edge;
import com.gyan.datastructure.tree.v1.binarytree.Node;
import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.apache.commons.lang3.ArrayUtils;

import java.util.*;
import java.util.stream.Collectors;

public class BacktrackProblems {

    private static String COLORS[] = {"", "BLUE", "GREEN", "RED", "YELLOW",
            "ORANGE", "PINK", "BLACK", "BROWN", "WHITE", "PURPLE"};
    private static int[] dirX= { 2, 1, -1, -2, -2, -1, 1, 2, 2 };;
    private static int[] dirY=  { 1, 2, 2, 1, -1, -2, -2, -1, 1 };
    private static int[] mazeDirX = {1,0};
    private static int[] mazeDirY = {0,1};

        // program to generate all permutation of string
    public static void solve1(Character[] basket, int i, int n) {
        if (i == n) {
            System.out.println(new String(ArrayUtils.toPrimitive(basket)));
            return;
        }

        for (int l = i; l < n; l++) {
            ArrayUtil.swap(basket, i, l);
            solve1(basket, i + 1, n);
            ArrayUtil.swap(basket, i, l);
        }
    }
    public static void solve1(String basket, int i, int n) {

        char[] charBasket = basket.toCharArray();
        Character[] objectBasket = ArrayUtils.toObject(charBasket);
        solve1(objectBasket, i, n);

    }

    //n-queen problem
    public static boolean isValid(int[][] chess,int row,int col){
        if(row<0 ||row>=chess.length||col<0||col>=chess.length){
            return false;
        }
        if(chess[row][col] == 1)
            return false;

        int i=row;
        while (i>=0){
            if(chess[i][col] == 1)
                return false;
            i--;
        }
        int j=col;
        while (j>=0){
            if(chess[row][j] == 1)
                return false;
            j--;
        }
        i=row;j=col;
        while (i>=0 && j>=0){
            if(chess[i][j] == 1)
                return false;
            i--;j--;
        }
        i=row;j=col;
        while (i>=0 && j<chess.length){
            if(chess[i][j] == 1)
                return false;
            i--;j++;
        }
        return true;
    }
   //all possible solution
    public static void nQueen(int[][] chess, int row , int n, String path, List<String> output){
        if(n==0){
            output.add(path);
            return;
        }
        for (int i = 0; i <chess.length ; i++) {

            if(isValid(chess,row,i)){
                chess[row][i]=1;
                nQueen(chess,row+1,n-1,path+"("+row+","+i+")-->",output);
                chess[row][i]=0;
            }
        }
    }
    //single possible solution
    public static String nQueenV1(int[][] chess, int row , int col,int n, String path){
        if(n==0){

            return path;
        }
        for (int i = 0; i <chess.length ; i++) {

            if(isValid(chess,row,i)){
                chess[row][i]=1;
             String  temp=   nQueenV1(chess,row+1,i,n-1,path+"("+row+","+i+")-->");
               if(temp!=null)
                   return temp;

                chess[row][i]=0;
            }
        }
        return null;
    }
    public static int countNQueens(int[][] chess,int row,int n){
        if(n==0)
            return 1;
        int count=0;
        for (int i = 0; i <chess.length ; i++) {
            if(isValid(chess,row,i)){
                chess[row][i] =1;
               count+= countNQueens(chess,row+1,n-1);
                chess[row][i]=0;
            }
        }
        return count;
    }
    //print all hamilton path
    public static void allHamiltonPath(Graph graph,int source,int destination, int n,boolean[] visited
    ,String path,List<String> output){

       visited[source] = true;
       path= path+source+"-->";
        for (Edge edge : graph.getNeighbours(source)) {
          if(edge.neighbour == destination && n-1==0){
              path=path+destination;
              output.add(path);
          }
          if(!visited[edge.neighbour]){
              allHamiltonPath(graph,edge.neighbour,destination,n-1,visited,path,output);
          }

        }
        visited[source] = false;

    }

    public static String hamiltonPath(Graph graph,int source,int destination, int n,boolean[] visited
            ,String path){

        visited[source] = true;
        System.out.println("processing vertex :"+source);
        path= path+source+"-->";
        System.out.println("exploring neighbour :"+graph.getNeighbours(source).stream().map(e->e.neighbour).collect(Collectors.toList()));
        for (Edge edge : graph.getNeighbours(source)) {
            if(edge.neighbour == destination && n-1==0){
               return path + destination;

            }
            if(!visited[edge.neighbour]){
                 String temp = hamiltonPath(graph,edge.neighbour,destination,n-1,visited,path);
                 if(temp!=null)
                     return temp;
            }

        }
        visited[source] = false;
        return null;
    }

    public static boolean isValidColor(Graph graph,int[] color,int source,int c){
        for (Edge edge : graph.getNeighbours(source)) {
            if(color[edge.neighbour]==c)
                return false;
        }
        return true;
    }

    public static boolean kColorable(Graph graph,int[] color,int source,int numOfVertices,int totalColor){
        if(source == numOfVertices) {
           return true;
        }
        for (int colorIndex = 1; colorIndex <=totalColor ; colorIndex++) {
            if(isValidColor(graph,color,source,colorIndex)){
                color[source] = colorIndex;
                if(kColorable(graph,color,source+1,numOfVertices,totalColor)){
                    return  true;
                }

            }
        }
        color[source] = -1;
        return false;
    }

    //graph coloring using greedy
    public static Map<Integer,Integer> graphColoring(Graph graph,int n){
        Map<Integer, Integer> result = new HashMap<>();
        for (int u = 0; u < n; u++) {
            Set<Integer> neighbourColor = new TreeSet<>();
            for (Edge edge : graph.getNeighbours(u)) {
                if(result.containsKey(edge.neighbour)){
                    neighbourColor.add(result.get(edge.neighbour));
                }
            }
            int color = 1;
            for (int c : neighbourColor) {
                if(c!=color)
                    break;
                color++;
            }
            result.put(u,color);
        }
        return result;
    }
    //knight tour problem
    public static boolean isValidPosition(int[][] graph,int row,int col){
        return row>=0&&row<graph.length&&col>=0&&col<graph[row].length;

    }
    public static void knightTour(int[][] graph,int row,int col,int n,int step){

        graph[row][col] = step;
        if(step == n){
            System.out.println("found solution");
            for (int[] ints : graph) {
                ArrayUtil.printArray(ints);
            }
            System.out.println("solution printed");
            graph[row][col] = 0;
            return;
        }



        for (int i = 0; i < dirX.length ; i++) {
            int nextX = row+dirX[i];
            int nextY = col+dirY[i];
            if(isValidPosition(graph,nextX,nextY) && graph[nextX][nextY] == 0){
                knightTour(graph,nextX,nextY,n,step+1);
            }
        }
        graph[row][col] = 0;

    }
    public static boolean isValidKnightPath(int[][] graph,int x,int y){
        if(x<0||x>=graph.length||y<0||y>= graph.length)
            return false;
        return true;
    }
    //approach 2nd
    public static void knightTour1(int[][] graph,int x,int y,int n,int step){
        if(n==step){
            System.out.println("found solution");
            for (int[] ints : graph) {
                ArrayUtil.printArray(ints);
            }
            System.out.println("solution printed");
        }

        for (int i = 0; i <8 ; i++) {
            int newX = x+dirX[i];
            int newY = y+dirY[i];
            if(isValidKnightPath(graph,newX,newY)&&graph[newX][newY] == 0){
                graph[newX][newY] = step+1;
                knightTour1(graph,newX,newY,n,step+1);
                graph[newX][newY] = 0;

            }
        }

    }
    //maze problem find first path only
    public static String solveMaze1(int[][] maze,int srcX,int srcY,int destX,int destY,String path){
        if(srcX == destX && srcY == destY){
            path=path+"("+destX+","+destY+")";

            return path;
        }

        maze[srcX][srcY] = 1;
        for (int i = 0; i < mazeDirX.length ; i++) {
            int tempX = srcX+mazeDirX[i];
            int tempY = srcY+mazeDirY[i];
            if(isValidMazePath(maze,tempX,tempY) && maze[tempX][tempY] == 0){
             path =    solveMaze1(maze,tempX,tempY,destX,destY,path+"("+srcX+","+srcY+")-->");
             if(path != null)
                 return path;
            }
        }
        maze[srcX][srcY] = 0;
        return null;
    }

    //maze problem all path
    public static void solveMaze(int[][] maze,int srcX,int srcY,int destX,int destY,String path){
        if(srcX == destX && srcY == destY){
            path=path+"("+destX+","+destY+")";
            System.out.println(path);
            return;
        }

        maze[srcX][srcY] = 0;
        for (int i = 0; i < mazeDirX.length ; i++) {
            int tempX = srcX+mazeDirX[i];
            int tempY = srcY+mazeDirY[i];
            if(isValidMazePath(maze,tempX,tempY) && maze[tempX][tempY] == 1){
                solveMaze(maze,tempX,tempY,destX,destY,path+"("+srcX+","+srcY+")-->");
            }
        }
        maze[srcX][srcY] = 1;

    }

    private static boolean isValidMazePath(int[][] maze, int tempX, int tempY) {
        if(tempX<0||tempX>=maze.length||tempY<0||tempY>=maze[tempX].length)
            return false;
        return true;
    }

    //sudoku implementation
    public static void printGrid(int[][] board,int rowIndex,int colIndex){
        int rowIndexOffset = rowIndex/3*Constants.BOX_SIZE;
        int colIndexOffset = colIndex/3*Constants.BOX_SIZE;
        for (int i = 0; i <Constants.BOX_SIZE ; i++) {
            for (int j = 0; j <Constants.BOX_SIZE ; j++) {
                System.out.print(board[rowIndexOffset+i][colIndexOffset+j]+"\t");
            }
            System.out.println();
        }
    }

    public static boolean validSudokuPosition(int[][] board,int rowIndex,int colIndex,int number){
        //check number in all column for particular row
        for (int i = 0; i <Constants.BOARD_SIZE ; i++) {
            if(board[rowIndex][i] == number)
                return false;
        }

        for (int i = 0; i <Constants.BOARD_SIZE ; i++) {
            if(board[i][colIndex] == number)
                return false;
        }

        int rowIndexOffset = rowIndex/3*Constants.BOX_SIZE;
        int colIndexOffset = colIndex/3*Constants.BOX_SIZE;
        for (int i = 0; i <Constants.BOX_SIZE ; i++) {
            for (int j = 0; j <Constants.BOX_SIZE ; j++) {
                if(board[rowIndexOffset+i][colIndexOffset+j] == number)
                    return false;
            }
        }
        return true;
    }

    public static boolean solveSudoku(int[][] board,int rowIndex,int colIndex){
        if(rowIndex == Constants.BOARD_SIZE &&
            ++colIndex == Constants.BOARD_SIZE){
            Utility.print2DArray(board,"","");
            return true;
        }
        if(rowIndex == Constants.BOARD_SIZE)
            rowIndex = 0;
        if(board[rowIndex][colIndex] !=0)
           return solveSudoku(board,rowIndex+1,colIndex);

        for (int i = Constants.MIN; i <=Constants.MAX ; i++) {
            if(validSudokuPosition(board,rowIndex,colIndex,i)){
                board[rowIndex][colIndex] = i;
                if(solveSudoku(board,rowIndex+1,colIndex)){
                    return true;
                }
                board[rowIndex][colIndex] = 0;
            }
        }
        return false;
    }

    public static boolean solveSudokuColumnWise(int[][] board,int rowIndex,int colIndex){
        if(colIndex == Constants.BOARD_SIZE &&
                ++rowIndex == Constants.BOARD_SIZE){
            Utility.print2DArray(board,"","");
            return true;
        }
        if(colIndex == Constants.BOARD_SIZE) {
            colIndex=0;
        }
        if(board[rowIndex][colIndex] !=0)
            return solveSudokuColumnWise(board,rowIndex,colIndex+1);

        for (int i = Constants.MIN; i <=Constants.MAX ; i++) {
            if(validSudokuPosition(board,rowIndex,colIndex,i)){
                board[rowIndex][colIndex] = i;
                if(solveSudokuColumnWise(board,rowIndex,colIndex+1)){
                    return true;
                }
                board[rowIndex][colIndex] = 0;
            }
        }
        return false;
    }

    public static boolean solveSudoku1(int[][] matrix,int row,int col){
        if(col == matrix[0].length){
            row+=1;
            col=0;
            if(row==matrix.length){
                Utility.print2DArray(matrix,"","");
                return true;
            }
        }

        if(matrix[row][col] !=0){
            return solveSudoku1(matrix,row,col+1);
        }

        for (int i=1;i<=9;i++){
            if(validSudokuPosition(matrix,row,col,i)){
                matrix[row][col] =i;
                if(solveSudoku1(matrix,row,col+1)){
                    return true;
                }
                matrix[row][col]=0;
            }
        }
        return false;
    }

    //determine a path exists from the root of the tree to a leaf node.
    // it may not contains any zero
    public static boolean solve2(Node root){
        if(root == null )
            return true;
        if( root.data == 0)
            return false;
        return solve2(root.left)||solve2(root.right);
    }

    //find first path not containing null
    public static String solve2V1(Node root){
        if(root == null)
            return "";
        if(root.data == 0)
            return null;

        String leftPath = solve2V1(root.left);
        if(leftPath != null)
            return root.data+"-->"+leftPath;
        String rightPath = solve2V1(root.right);
        if(rightPath != null)
            return root.data+"-->"+rightPath;

        return null;
    }

    public static String solve2V2(Node root){
        if(root == null || root.data == 0)
            return null;


        if(root.left == null && root.right == null)
            return root.data+"";

        String  path = solve2V2(root.left);
         if(path != null)
             return root.data+"-->"+path;

        path = solve2V2(root.right);
        if(path != null)
            return root.data+"-->"+path;

        return null;
    }
}
