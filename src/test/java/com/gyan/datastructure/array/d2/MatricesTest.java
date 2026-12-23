package com.gyan.datastructure.array.d2;

import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatricesTest {

   public int[][] matrices;
    @BeforeEach
    void setup(){
        matrices= new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9},
                {10, 11, 12}
        };
    }

    @Test
    void printRowWise(){
       Matrices.printRowWise(matrices);
    }
    @Test
    void printColumnWise(){
        Matrices.printColumnWise(matrices);
    }


    @Test
    void spiralPrint() {
        int[][] matrices = {
                {1,2,3,4},
                {12,13,14,5},
                {11,16,15,6},
                {10,9,8,7}
        };
        Matrices.spiralPrint(matrices);
    }

    @Test
    void rangeSum() {
        int[][] matrix = {
                {3,0,1,4,2},
                {5,6,3,2,1},
                {1,2,0,1,5},
                {4,1,0,1,7},
                {1,0,3,0,5}
        };
        System.out.println(Matrices.rangeSum(matrix,1,2,2,4));
    }

    @Test
    void solve1() {
        int[][] arr = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };
        Utility.print2DArray(arr,"","");
        Matrices.solve1(arr);
        System.out.println();
        Utility.print2DArray(arr,"","");

    }
}
