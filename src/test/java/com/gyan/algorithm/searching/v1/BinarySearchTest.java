package com.gyan.algorithm.searching.v1;

import org.junit.jupiter.api.Test;

class BinarySearchTest {

    @Test
    void solve4() {

        int[] arr = {5,10,28,37,46,55};
        int start = 0;
        int end = arr.length-1;
        int key = 45;
        System.out.println(BinarySearch.solve4(arr,start,end,key));
    }
}
