package com.gyan.datastructure.array.v1;

import com.gyan.problemsolving.array.ArrayProblem;
import com.gyan.util.ArrayUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void rearrangeArray() {
        int[] nums = {1,2,3,4,5,6,7,8};
        ArrayUtil.printArray(nums);
       Problem.rearrangeArray(nums);
        ArrayUtil.printArray(nums);
    }

    @Test
    void solve1V1() {

            //  int[] arr = {10,20,20,30,30,30,30};
            int[] arr = {30,30,30,30};
            int result = Problem.solve1V1(arr,arr.length);
            for (int i = 0; i <result ; i++) {
                System.out.println(arr[i]);
            }

    }
    @Test
    void solve1V2() {
       // int[] arr = {10,20,20,30,30,30,30};
         int[] arr = {30,30,30,30};
        int result = Problem.solve1V2(arr);
        System.out.println(result);
    }


    @Test
    void solve10V1T1() {
        int[] arr = {2,3,10,6,4,8,1};
        System.out.println(Problem.solve10V2(arr));
    }
    @Test
    void solve10V1T2() {
        int[] arr = {7,9,5,6,3,2};
        System.out.println(Problem.solve10V2(arr));
    }
    @Test
    void solve10V1T3() {
        int[] arr = {30,10,8,2};
        System.out.println(Problem.solve10V2(arr));
    }

    @Test
    void solve11V1T1() {
        int[] arr = {10,10,10,25,30,30};
        System.out.println(Problem.solve11V1(arr));
    }
    @Test
    void solve11V1T2() {
        int[] arr = {10,10,10,10};
        System.out.println(Problem.solve11V1(arr));
    }
    @Test
    void solve11V1T3() {
        int[] arr = {10,20,30};
        System.out.println(Problem.solve11V1(arr));
    }

    @Test
    void solve12V1() {
        int[] arr = {1,0,1,1,1,1,0,1,1};
        System.out.println(Problem.solve12V1(arr));
    }
}