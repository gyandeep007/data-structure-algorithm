package com.gyan.problemsolving;

import com.gyan.problemsolving.array.ArrayProblem;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.LinkedList;

class ArrayProblemTest {

    @Test
    void reverseC1() {
        int[] arr = {1,2,3,4,5};
        ArrayProblem.print(arr);
        ArrayProblem.reverse(arr);
        ArrayProblem.print(arr);
    }
    @Test
    void reverseC2() {
        int[] arr = {1,2,3,4};
        ArrayProblem.print(arr);
        ArrayProblem.reverse(arr);
        ArrayProblem.print(arr);
    }

    @Test
    void secondmax() {
        int[] arr = {13,34,2,34,33,1};
        System.out.println("second max element:"+ArrayProblem.secondmax(arr));
    }

    @Test
    void moveZeros() {
        int[] arr = {0,1,0,4,12};
        ArrayProblem.moveZeros(arr);
        ArrayProblem.print(arr);
    }






    @Test
    void solve2V1() {
        int[] arr = {1,2,3,4,5};
        ArrayProblem.solve2V1(arr,1);
        ArrayProblem.print(arr);
    }

    @Test
    void solve3V1() {
        int[] arr = {7,10,4,10,6,5,2};
        ArrayProblem.solve3V1(arr,arr.length);
       // ArrayProblem.print(arr);
    }

    @Test
    void solve4V1() {
      //  int[] arr = {2,3,10,6,4,8,1};
        int[] arr = {10,20,30};
        int result = ArrayProblem.solve4V1(arr);
        System.out.println(result);
    }

    @Test
    void solve4V2() {
          int[] arr = {2,3,10,6,4,8,1};
      //  int[] arr = {10,20,30};
        int result = ArrayProblem.solve4V1(arr);
        System.out.println(result);
    }

    @Test
    void solve5V1() {
      //  int[] arr = {10,10,10,25,30,30};
        int[] arr = {10,30,30,30};
       // ArrayProblem.solve5V1(arr,arr.length);
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1,3);
    }

    @Test
    void solve6() {
        int[] arr = {3,-2,9,3,-2,4,9};
        int n =arr.length;
        int sum = 7;
        System.out.println(ArrayProblem.solve6(arr,n,sum));
    }

    @Test
    void solve() {
        int[] arr = {1,0,1,1,1,1,0,1,1};
        int n = arr.length;
        System.out.println(ArrayProblem.solve(arr,n));
    }

    @Test
    void moveZerosV1() {
        int[] arr = {0,1,0,3,12};
        ArrayProblem.moveZerosV1(arr);
        Utility.printArray(arr);
    }



    @Test
    void solve7() {
        int[] arr = {2,1,4,7,3,2,5};
        System.out.println(ArrayProblem.solve7(arr));
    }
}
