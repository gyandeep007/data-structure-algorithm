package com.grokking.dp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Leetcode576Test {

    @Test
    void findPaths() {
        Leetcode576 obj = new Leetcode576();
        System.out.println(obj.findPaths(1,3,3,0,1));
    }

    @Test
    void remainderTest(){
        int result = 3*3%5 ;
        System.out.println(result);
    }
}
