package com.gyan.datastructure.tree.v2.bst;

import java.util.*;

public class ListTest {

    public static void print(List<Integer> nums){
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt((int[] a)->a[0]).thenComparing((int[] a)->a[1]));
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        print(list);
    }
}
