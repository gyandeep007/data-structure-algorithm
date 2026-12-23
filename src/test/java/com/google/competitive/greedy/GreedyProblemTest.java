package com.google.competitive.greedy;

import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;

import static org.junit.jupiter.api.Assertions.*;

class GreedyProblemTest {

    @Test
    void solve1() {
        int[] coins = {1,2,5,10,20,50,100,500,1000};
        System.out.println(GreedyProblem.solve1(coins,8));
    }

    @Test
    void solve2() {
        int[][] items = {
                {100,20},
                {60,10},
                {120,30}
        };
        System.out.println(GreedyProblem.solve2(items,50));
    }

    @Test
    void arraySortingTest() {
        int[][] items = {
                {100,20},
                {60,10},
                {120,30}
        };
        Utility.print2DArray(items,"row","col");
        Arrays.sort(items, Comparator.comparingInt((int[] arr)->arr[1]));
        Utility.print2DArray(items,"row","col");

    }

    @Test
    void dequeueTest(){
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addLast(2);
        deque.addLast(4);
        deque.addLast(6);

        deque.addFirst(1);
        deque.addFirst(3);
        deque.addFirst(5);

        System.out.println(deque);
        while (!deque.isEmpty()){
            System.out.println(deque.removeFirst());
        }
    }
}
