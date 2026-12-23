package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinHeightBSTTest {

    @Test
    void solve() {
        int[] arr = {1,2,5,7,10,13,14,15,22};
        MinHeightBST.Node root = MinHeightBST.solve(arr,0, arr.length-1);
        System.out.println(root);
    }
}
