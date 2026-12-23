package com.gyan.problemsolving.slidingwindow;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class BruteForceProblemTest {

    @Test
    void solve() {
        int[] arr = {1,2,3,4};
        System.out.println(BruteForceProblem.solve2V1(arr));
    }

    @Test
    void solve2V2() {
        int[] arr = {1,2,3,4};
        System.out.println(BruteForceProblem.solve2V2(arr));
    }


    @Test
    void mapPrint() {
       Map<Character,Integer> map = new HashMap<>();
       map.put('a',1);
       map.put('b',2);
       map.put('c',3);
        System.out.println(map.size());
    }
}
