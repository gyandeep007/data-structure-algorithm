package com.neetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SortArrayTest {

    @Test
    void sort() {
        int[] arr = {1,0,0,1,0,1,0,1};
        SortArray.sort(arr);
        print(arr);
    }

    public void print(int[] arr){
        for (int n:arr){
            System.out.print(n+"\t");
        }
    }
}
