package com.gyan.problemsolving.dp;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Stack;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void solve() {
      //  int[] arr = {10,5,15,20,2,30};
        int[] arr = {8,7,6,10};
        int n = arr.length;
        System.out.println(Problem.solve1(arr,n));
    }

    @Test
    void solve2() {
        int[] arr = {10,5,15,20,2,30};
       // int[] arr = {8,7,6,10};
      //  int[] arr = {10,20,30,40,50};
        int n = arr.length;
        System.out.println(Problem.solve2(arr,n));
        ArrayDeque<Integer> stack = new ArrayDeque<>();
    }

    @Test
    void minJumps() {
        int[] arr = {0,10,20};
        System.out.println(Problem.minJumps(arr));
    }
}
