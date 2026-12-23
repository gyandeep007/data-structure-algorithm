package com.gyan.datastructure.stack.v1;

import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void solve1() {
        String exp = "[{(){]";
        System.out.println(Problem.solve1(exp));
    }

    @Test
    void ngr() {
        int[] arr = {4,5,2,25};
        int n = arr.length;
        int[] ngr = Problem.ngr(arr,n);
        ArrayUtil.printArray(ngr);
    }

    @Test
    void ngl() {
        int[] arr = {24,11,13,21,3};
        int n = arr.length;
        int[] ngr = Problem.ngl(arr,n);
        ArrayUtil.printArray(ngr);
    }

    @Test
    void nsr() {
        int[] arr = {4,5,2,0};
        int n = arr.length;
        int[] ngr = Problem.nsr(arr,n);
        ArrayUtil.printArray(ngr);
    }

    @Test
    void nsl() {
        int[] arr = {1, 6, 4, 10, 2, 5};
        int n = arr.length;
        int[] nsl = Problem.nsl(arr,n);
        ArrayUtil.printArray(nsl);
    }

    @Test
    void solve2() {
        int[] arr = {10, 4, 5, 90, 120, 80};
        int n = arr.length;
        int[] output = Problem.solve2(arr,n);
        ArrayUtil.printArray(output);
    }

    @Test
    void solve3() {
        int[] arr = {6, 2, 5, 4, 5, 1, 6};
        int n = arr.length;
        int output = Problem.solve3(arr,n);
        System.out.println(output);
    }

    @Test
    void solve4() {
        int[][] arr= {
                {0,1,1,0},
                {1,1,1,1},
                {1,1,1,1},
                {1,1,0,0}
        };
        int n = arr.length;
        System.out.println(Problem.solve4(arr,n));
    }

    @Test
    void solve5() {
        int[] arr = {3,0,1,0,4,0,2};
        int n = arr.length;
        int output = Problem.solve5(arr,n);
        System.out.println(output);
    }

    @Test
    void sortingTest(){
        int[] arr = {5,15,13,12};
        ArrayUtil.printArray(arr);

        ArrayUtil.printArray(arr);
    }

    @Test
    void solve10() {
        int[] arr = {1,3,3,2,4,1,5,3,2};
        System.out.println(Problem.solve10(arr));
    }

    @Test
    void solve11() {
        System.out.println(Problem.solve11("(()(()))"));
    }

    @Test
    void forLoopTest(){
        for (int i=1;i<0;i=i+1){
            System.out.println(i);
        }
    }

    @Test
    void testSolve10() {

        int[] arr = {2,1,5,6,2,3};
        System.out.println(Problem.solve10(arr));
    }

    @Test
    void stringTest(){

    }

    @Test
    void maximalRectangle() {
        char[][] matrix = {
                {'1','0','1','0','0'},
                {'1','0','1','1','1'},
                {'1','1','1','1','1'},
                {'1','0','0','1','0'}
        };
        System.out.println(Problem.maximalRectangle(matrix));
    }
}
