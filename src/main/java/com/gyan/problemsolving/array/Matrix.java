package com.gyan.problemsolving.array;

public class Matrix {

    //search in sorted 2d matrix
    public static boolean solve1(int[][] mat,int target){
        int row=0;
        int col= mat[0].length-1;
        while (row<mat.length && col>=0){
            if(mat[row][col]==target)
                return true;
            else if(mat[row][col]<target){
                row=row+1;
            }else{
                col=col-1;
            }
        }
        return false;
    }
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

    //rotate 2d matrix by 90 degree clockwise
    public static int[][] solve2(int[][] mat){
        int n = mat.length-1;
        int[][] rotated = new int[mat.length][mat.length];
        for (int i = 0; i <mat.length ; i++) {
            for (int j = 0; j <mat.length ; j++) {
               rotated[j][n-i] =mat[i][j];
            }
        }
        return rotated;
    }

    //matrix spiral
    public static void solve3(int[][] mat){
        int row=0;
        int col = 0;
        int width = mat[0].length-1;
        int height = mat.length-1;
        boolean goingDown=true;
        while (row>=0 && row< mat.length && col>=0 && col <mat[0].length){
            System.out.print(mat[row][col]+"\t");
            if(goingDown){
                if(col ==0 || row ==height){
                    goingDown=false;
                    if(row ==height)
                        col+=1;
                    else
                        row+=1;

                }else {
                    row+=1;
                    col-=1;
                }

            }else {
                if(row ==0 || col == width){
                    goingDown=true;
                    if(col ==width )
                        row+=1;
                    else
                        col+=1;
                }else{
                    col+=1;
                    row-=1;
                }
            }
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

    public static int getMaxSumSubMatrix(int[][] matrix){
        int n = matrix.length;
        int maxSum=Integer.MIN_VALUE;
        for (int startRow=0;startRow<n;startRow++){
            for (int endRow=startRow;endRow<n;endRow++){
                for (int startCol=0;startCol<n;startCol++){
                    for (int endCol=startCol;endCol<n;endCol++){
                        int currentSum=0;
                        for (int i=startRow;i<=endRow;i++){
                            for (int j=startCol;j<=endCol;j++){
                                currentSum+=matrix[i][j];
                            }
                        }
                        maxSum=Math.max(maxSum,currentSum);
                    }
                }
            }
        }
        return maxSum;
    }

    public static int getMaxSumSubMatrixV1(int[][] matrix){
        int n = matrix.length;
        int maxSum=Integer.MIN_VALUE;

        for (int startRow=0;startRow<n;startRow++){
            for (int endRow=startRow;endRow<n;endRow++){
                for (int startCol=0;startCol<n;startCol++){
                    for (int endCol=startCol;endCol<n;endCol++){
                        maxSum=Math.max(maxSum,rangeSum(matrix,startRow,startCol,endRow,endCol));
                    }
                }
            }
        }
        return maxSum;
    }

    public static int getMaxSumSubMatrixV2(int[][] matrix){
        int n = matrix.length;
        int maxSum=Integer.MIN_VALUE;

        for (int i=0;i<n;i++){

            int[] prefix= new int[n];
            for (int j=i;j<n;j++){

                for (int k=0;k<n;k++){
                    prefix[k]+=matrix[j][k];
                }
                maxSum=Math.max(maxSum,maxSubarraySum(prefix));
            }
        }
        return maxSum;
    }

    public static int maxSubarraySum(int[] arr){
        int maxSum=Integer.MIN_VALUE;
        int currSum=0;
        for (int num:arr){
            currSum=Math.max(currSum+num,num);
            maxSum=Math.max(maxSum,currSum);
        }
        return maxSum;
    }


    public static void columnSumMatrix(int[][] matrix){
        int row=matrix.length;
        int col=matrix[0].length;
        for (int c=0;c<col;c++){
            for (int r=1;r<row;r++){
                if(matrix[r][c]>0){
                    matrix[r][c]+=matrix[r-1][c];
                }
            }
        }
    }

}
