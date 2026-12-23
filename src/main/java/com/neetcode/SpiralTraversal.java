package com.neetcode;

public class SpiralTraversal {

    public static void solve(int[][] matrix){
        int sr = 0;
        int er = matrix.length-1;
        int sc=0;
        int ec = matrix[0].length-1;

        while (sr<=er && sc <= ec){
            for (int i = sc; i <=ec ; i++) {
                System.out.print(matrix[sr][i]);
            }
            for (int i = sr+1; i <=er ; i++) {
                System.out.print(matrix[i][ec]);
            }
            for (int i = ec-1; i >=sc ; i--) {
                System.out.print(matrix[er][i]);
            }
            for (int i = er-1; i >sr ; i--) {
                System.out.print(matrix[i][sc]);
            }
            sr++;
            er--;
            sc++;
            ec--;
        }


    }

}
