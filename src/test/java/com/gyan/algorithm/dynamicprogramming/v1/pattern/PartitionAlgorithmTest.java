package com.gyan.algorithm.dynamicprogramming.v1.pattern;

import com.gyan.algorithm.dynamicprogramming.v1.Constants;
import com.gyan.util.ArrayUtil;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PartitionAlgorithmTest {

    @Test
    void solve1V1() {
        int[] arr = {10,30,5,60};
        int start = 0;
        int end = arr.length-1;
        System.out.println(PartitionAlgorithm.solve1V1(arr,start,end));
    }

    @Test
    void solve1V2() {
        int[] arr = {10,30,5,60};
        int start = 0;
        int end = arr.length-1;
        int[][] twoD = Constants.getTwoD(arr.length, arr.length);
        ArrayUtil.fill2DArray(twoD,-1);
        System.out.println(PartitionAlgorithm.solve1V2(arr,start,end));
    }

    @Test
    void solve2v1() {
        String s1 = "bababcbadcd";
        int start = 0;
        int end = s1.length()-1;
        System.out.println(PartitionAlgorithm.solve2v1(s1,start,end));
    }

    @Test
    void solve3v1() {
        String exp = "F|T^F";
        int ways = PartitionAlgorithm.solve3v1(exp,0,exp.length()-1,true);
        System.out.println("The total number of ways: " + ways);
    }

    @Test
    void solve3v2() {
        String exp = "F|T^F";
        System.out.println(exp.substring(0,0));
    }

    @Test
    void solve4v1(){

//            String s1 = "coder";
//            String s2 = "ocred";
        String s1 = "great";
        String s2 = "rgate";

            boolean ways = PartitionAlgorithm.solve4v1(s1,s2);
            System.out.println("The total number of ways: " + ways);

    }

    @Test
    void stringTest(){
        int i=2;
        String s1 = "great";
        String s2 = "rgate";
        System.out.println(s1.substring(i)+":"+s2.substring(0,s2.length()-i));
    }

    @Test
    void solve5() {
        String[] words = {"3141","5","31","2","4159","9","42"};
        System.out.println(PartitionAlgorithm.solve5("3141592",words));
    }
}
