package com.gyan.datastructure.heap;

import com.gyan.util.ArrayUtil;
import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void solve1() {
        int[] arr = {9,8,7,19,18};
        int k=2;
        ArrayUtil.printArray(arr);
        Problem.solve1(arr,k);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve2() {
        int[] arr = {8,6,4,10,9};
        Problem.solve2(arr,4);
    }

    @Test
    void solve3() {
        int[] arr = {10,30,5,40,38,80,70};
        Problem.solve3(arr,3,35);
    }
    @Test
    void solve4() {
        int[] arr = {10,30,5,40,38,80,70};
        Problem.solve4(arr,3,35);
    }


    @Test
    void solve5() {
        int[] arr = {4,3,2,6};
        int n = arr.length;
        System.out.println(Problem.solve5(arr,n));
    }

    @Test
    void solve6() {
        int[][] events = {
                {1,4},
                {4,4},
                {2,2},
                {3,4},
                {1,1}
        };
        System.out.println(Problem.solve6(events));
    }

    @Test
    void removeTest(){
        PriorityQueue<Pair<Integer,Integer>> pq = new PriorityQueue<>(Comparator.comparingInt(pair->-pair.getKey()));
        Pair<Integer,Integer> pair1 = Pair.of(1,1);
        Pair<Integer,Integer> pair2 = Pair.of(2,2);
        Pair<Integer,Integer> pair3 = Pair.of(3,3);
        Pair<Integer,Integer> pair4 = Pair.of(4,4);
        pq.add(pair1);
        pq.add(pair2);
        pq.add(pair3);
        pq.add(pair4);
        System.out.println(pq);
        pq.remove(pair2);
        System.out.println(pq);
    }

    @Test
    void priorityTest() {
        Problem.priorityTest();
    }

    @Test
    void solve7() {
        int[][] arr= {
                {1,5,9,21},
                {-1,0},
                {-124,81,121},
                {3,6,12,20,150}
        };
        System.out.println(Problem.solve7(arr));
    }

    @Test
    void testPriorityQueueWithMultipleValue() {
        List<ValueStore> valueStores = List.of(
                ValueStore.of("ram",1,2,3),
                ValueStore.of("shyam",1,1,4)

        );
        Problem.testPriorityQueueWithMultipleValue(valueStores);
    }

    @Test
    void kthSmallest() {
        int[] arr = {7, 10, 4, 3, 20, 15};
        int k = 3;
        int smallest = Problem.kthSmallest(arr, k);
        System.out.println(smallest);
    }
}
