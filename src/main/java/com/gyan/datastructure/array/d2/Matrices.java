package com.gyan.datastructure.array.d2;

import java.util.NavigableMap;
import java.util.SortedMap;

public class Matrices {

    public static void printRowWise(int[][] matrices){
        for (int row=0;row<matrices.length;row++) {
            for (int column = 0; column < matrices[row].length; column++) {
                System.out.print(matrices[row][column] + "\t");
            }
            System.out.println();
        }

    }
    public static void printColumnWise(int[][] matrices){
        for (int column=0;column<matrices[0].length;column++){
        for (int row=0;row< matrices.length;row++) {

            System.out.print(matrices[row][column] + "\t");
        }
            System.out.println();
        }
    }

    public static void spiralPrint(int[][] matrices){
        int startColumn=0;
        int endColumn=matrices[0].length-1;
        int startRow=0;
        int endRow=matrices.length-1;

        while (startColumn<=endColumn && startRow <= endRow){
            //Top
            for (int column=startColumn;column<=endColumn;column++)
                System.out.print(matrices[startRow][column]+"\t");

            //Right
            for (int row=startRow+1;row<=endRow;row++)
                System.out.print(matrices[row][endColumn]+"\t");

            //Bottom
            for (int column=endColumn-1;column>=startColumn;column--) {
                if(startRow==endRow)
                    break;
                System.out.print(matrices[endRow][column] + "\t");

            }

            //Left
            for (int row=endRow-1;row>=startRow+1;row--) {
                if(startColumn==endColumn)
                    break;
                System.out.print(matrices[row][startColumn] + "\t");

            }

            startColumn++;
            endColumn--;
            startRow++;
            endRow--;
        }
    }

    public static int[][] getSumMatrix(int[][] matrix){
        int[][] sumMatrix = new int[matrix.length][matrix[0].length];
        sumMatrix[0][0] = matrix[0][0];
        for (int i = 1; i <matrix[0].length ; i++) {
           sumMatrix[0][i] = sumMatrix[0][i-1]+matrix[0][i];
        }
        for (int i = 1; i <matrix[0].length ; i++) {
            sumMatrix[i][0] = sumMatrix[i-1][0]+matrix[i][0];
        }
        for (int i = 1; i <matrix.length ; i++) {
            for (int j = 1; j <matrix[i].length ; j++) {
                sumMatrix[i][j] = sumMatrix[i-1][j]+ sumMatrix[i][j-1]-sumMatrix[i-1][j-1]+matrix[i][j];
            }
        }
        return sumMatrix;
    }

    public static int rangeSum(int[][] matrix,int x1,int y1,int x2,int y2){
        int[][] sum = getSumMatrix(matrix);

        int total = sum[x2][y2];
        if(y1>0){
            total=total-sum[x2][y1-1];
        }
        if(x1>0){
            total = total-sum[x1-1][y2];
        }
        if(x1>0&&y1>0){
            total=total+sum[x1-1][y1-1];
        }
        return total;

    }

    //transpose of matrix
    public static void solve1(int[][] matrix){
        for(int row=0;row<matrix.length;row++){
            for (int col = row+1;col<matrix[0].length;col++){
                int temp = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = temp;
            }
        }
    }
}
