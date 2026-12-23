package com.grokking.dp.patterns;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SubsetTest {

    @Test
    void findSubsets() {
        int[] arr ={1,2,3};
        System.out.println(Subset.findSubsets(arr));
    }

    @Test
    void findSubsetsRecursive() {
        int[] arr ={1,2,3};
        List<List<Integer>> subsets = new ArrayList<>();
        Subset.findSubsetsRecursive(arr,0,new ArrayList<>(),subsets);
        for(List<Integer> subset:subsets)
            System.out.println(subset);
    }

    @Test
    void testFindSubsetsRecursive() {
    }
}
